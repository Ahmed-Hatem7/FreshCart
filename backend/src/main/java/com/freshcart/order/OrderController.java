package com.freshcart.order;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.freshcart.common.ApiResponse;
import com.freshcart.order.dtos.inputs.CreateOrderRequest;
import com.freshcart.order.dtos.outputs.CheckoutSessionResponse;
import com.freshcart.order.dtos.outputs.OrderResponse;
import com.freshcart.user.User;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/{cartId}")
    public ResponseEntity<ApiResponse<OrderResponse>> createCashOrder(
            @AuthenticationPrincipal User currentUser,
            @PathVariable UUID cartId,
            @Valid @RequestBody CreateOrderRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.of(orderService.createCashOrder(currentUser, cartId, request)));
    }

    @PostMapping("/checkout-session/{cartId}")
    public ResponseEntity<CheckoutSessionResponse> createCheckoutSession(
            @AuthenticationPrincipal User currentUser,
            @PathVariable UUID cartId,
            @Valid @RequestBody CreateOrderRequest request,
            @RequestParam(required = false) String url) {
        return ResponseEntity.ok(orderService.createCheckoutSession(currentUser, cartId, request, url));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderResponse>> getUserOrders(
            @AuthenticationPrincipal User currentUser,
            @PathVariable UUID userId) {
        return ResponseEntity.ok(orderService.getUserOrders(currentUser, userId));
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getAllOrders(
            @AuthenticationPrincipal User currentUser) {
        return ResponseEntity.ok(orderService.getAllOrders(currentUser));
    }
}
