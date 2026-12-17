package com.freshcart.cart;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.freshcart.cart.dtos.output.CartResponse;
import com.freshcart.common.MessageResponse;
import com.freshcart.exception.BadRequestException;
import com.freshcart.exception.ResourceNotFoundException;
import com.freshcart.product.Product;
import com.freshcart.product.ProductRepository;
import com.freshcart.user.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    private Cart getOrCreateCart(User user) {
        return cartRepository.findByUserId(user.getId())
                .orElseGet(() -> cartRepository.saveAndFlush(Cart.builder().user(user).build()));
    }

    @Transactional
    public CartResponse getCart(User user) {
        Cart cart = getOrCreateCart(user);
        return CartResponse.of(cart, null);
    }

    @Transactional
    public CartResponse addProductToCart(User user, UUID productId) {
        Cart cart = getOrCreateCart(user);
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        Optional<CartItem> existing = cart.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(productId)).findFirst();
        if (existing.isPresent()) {
            CartItem item = existing.get();
            int newCount = item.getCount() + 1;

            if (newCount > product.getQuantity()) {
                throw new BadRequestException("Out of stock");
            }
            item.setCount(newCount);
            item.setPrice(product.getPrice());

        } else {
            if (product.getQuantity() < 1) {
                throw new BadRequestException("Out of stock");
            }
            CartItem newItem = CartItem.builder()
                    .cart(cart).count(1).price(product.getPrice()).product(product).build();
            cart.getItems().add(newItem);
        }
        Cart saved = cartRepository.saveAndFlush(cart);
        return CartResponse.of(saved, "Product added to cart");
    }

    @Transactional
    public CartResponse updateProductQuantity(User user, UUID productId, int count) {
        Cart cart = getOrCreateCart(user);
        CartItem item = cart.getItems().stream()
                .filter(i -> i.getProduct().getId().equals(productId)).findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Product not found in Cart"));
        if (count == 0) {
            cart.getItems().remove(item);
        } else {
            if (count > item.getProduct().getQuantity()) {
                throw new BadRequestException("Requested quantity exceeds available stock");
            } else {
                item.setCount(count);
                item.setPrice(item.getProduct().getPrice());
            }

        }
        Cart saved = cartRepository.saveAndFlush(cart);
        return CartResponse.of(saved, null);

    }

    @Transactional
    public CartResponse removeSpecificItem(User user, UUID productId) {
        Cart cart = getOrCreateCart(user);
        boolean removed = cart.getItems().removeIf(i -> i.getProduct().getId().equals(productId));

        if (!removed) {
            throw new ResourceNotFoundException("Resource not found");
        }
        Cart saved = cartRepository.saveAndFlush(cart);
        return CartResponse.of(saved, "Product removed");

    }

    @Transactional
    public MessageResponse clearCart(User user) {
        Cart cart = getOrCreateCart(user);
        cart.getItems().clear();
        cartRepository.saveAndFlush(cart);
        return new MessageResponse("success");

    }

}
