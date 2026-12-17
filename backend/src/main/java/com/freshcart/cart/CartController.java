package com.freshcart.cart;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.freshcart.cart.dtos.inputs.AddToCartRequest;
import com.freshcart.cart.dtos.inputs.UpdateCartRequest;
import com.freshcart.cart.dtos.output.CartResponse;
import com.freshcart.common.MessageResponse;
import com.freshcart.user.User;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    @GetMapping
    public ResponseEntity<CartResponse> getCart(@AuthenticationPrincipal User currentuser) {
        return ResponseEntity.ok(cartService.getCart(currentuser));
    }

    @PostMapping
    public ResponseEntity<CartResponse> addProduct(@AuthenticationPrincipal User currentuser,
            @Valid @RequestBody AddToCartRequest request) {
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(cartService.addProductToCart(currentuser, request.productId()));
    }

    @PutMapping("/{productId}")
    public ResponseEntity<CartResponse> updateProductQuantity(@AuthenticationPrincipal User currentuser,
            @PathVariable UUID productId, @Valid @RequestBody UpdateCartRequest request) {
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(cartService.updateProductQuantity(currentuser, productId, request.count()));
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<CartResponse> deleteSpecificProduct(@AuthenticationPrincipal User currentuser,
            @PathVariable UUID productId) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(cartService.removeSpecificItem(currentuser, productId));
    }

    @DeleteMapping
    public ResponseEntity<MessageResponse> clearCart(@AuthenticationPrincipal User currentuser) {
        return ResponseEntity.ok(cartService.clearCart(currentuser));

    }

}
