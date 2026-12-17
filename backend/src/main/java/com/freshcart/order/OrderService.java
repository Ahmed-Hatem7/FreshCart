package com.freshcart.order;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.freshcart.cart.Cart;
import com.freshcart.cart.CartItem;
import com.freshcart.cart.CartRepository;
import com.freshcart.exception.BadRequestException;
import com.freshcart.exception.ForbiddenException;
import com.freshcart.exception.ResourceNotFoundException;
import com.freshcart.order.dtos.inputs.CreateOrderRequest;
import com.freshcart.order.dtos.inputs.ShippingAddressRequest;
import com.freshcart.order.dtos.outputs.CheckoutSessionResponse;
import com.freshcart.order.dtos.outputs.OrderResponse;
import com.freshcart.product.Product;
import com.freshcart.user.Role;
import com.freshcart.user.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;

    private Order CreateOrderFromCart(User currentuser, UUID cartId, ShippingAddressRequest addressrequest,
            PaymentMethodType paymentMethod, boolean isPaid) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Not Found"));
        if (!cart.getUser().getId().equals(currentuser.getId())) {
            throw new ForbiddenException("Your are not authorized to acess this cart");
        }
        if (cart.getItems().isEmpty()) {
            throw new BadRequestException("Cart is empty");
        }
        ShippingAddress address = ShippingAddress.builder()
                .details(addressrequest.details())
                .phone(addressrequest.phone()).city(addressrequest.city()).build();

        Order order = Order.builder()
                .user(currentuser).shippingAddress(address).paymentMethodType(paymentMethod).isPaid(isPaid)
                .isDelivered(false).taxPrice(BigDecimal.ZERO).shippingPrice(BigDecimal.ZERO).build();

        BigDecimal itemsTotal = BigDecimal.ZERO;
        for (CartItem cartItem : cart.getItems()) {
            Product product = cartItem.getProduct();
            if (cartItem.getCount() > product.getQuantity()) {
                throw new BadRequestException("Not enough stock");
            }
            product.setQuantity(product.getQuantity() - cartItem.getCount());
            product.setSold(product.getSold() + cartItem.getCount());
            OrderItem orderItem = OrderItem.builder()
                    .order(order).product(product).count(cartItem.getCount()).price(product.getPrice()).build();
            order.getItems().add(orderItem);
            itemsTotal = itemsTotal.add(product.getPrice().multiply(BigDecimal.valueOf(cartItem.getCount())));
        }
        order.setTotalOrderPrice(itemsTotal.add(order.getTaxPrice()).add(order.getShippingPrice()));
        Order saved = orderRepository.saveAndFlush(order);
        cart.getItems().clear();
        cartRepository.saveAndFlush(cart);
        return saved;

    }

    @Transactional
    public OrderResponse createCashOrder(User currentUser, UUID cartId, CreateOrderRequest request) {
        return OrderResponse
                .of(CreateOrderFromCart(currentUser, cartId, request.shippingAddress(), PaymentMethodType.Cash, false));
    }

    @Transactional
    public CheckoutSessionResponse createCheckoutSession(User currentUser, UUID cartId, CreateOrderRequest request,
            String originUrl) {
        CreateOrderFromCart(currentUser, cartId, request.shippingAddress(), PaymentMethodType.Card, true);

        String baseUrl = (originUrl != null && !originUrl.isBlank())
                ? originUrl.trim()
                : "http://localhost:4200";

        String successUrl = baseUrl + "/allorders";
        String cancelUrl = baseUrl + "/cart";
        return new CheckoutSessionResponse("success",
                new CheckoutSessionResponse.SessionData(successUrl, successUrl, cancelUrl));

    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getUserOrders(User currenUser, UUID userId) {
        if (!userId.equals(currenUser.getId()) && currenUser.getRole() != Role.ADMIN) {
            throw new ForbiddenException("UnAuthorized access");
        }
        return orderRepository.findByUserIdOrderByCreatedAtDesc(userId).stream().map(OrderResponse::of).toList();
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getAllOrders(User currenUser) {
        if (currenUser.getRole() != Role.ADMIN) {
            throw new ForbiddenException("UnAuthorized");
        }
        return orderRepository.findAll().stream().map(OrderResponse::of).toList();
    }

}
