import { Component, inject, OnInit } from '@angular/core';
import { CartService } from '../../../shared/services/cart/cart.service';
import { Cart } from '../../../shared/interfaces/cart-details';
import { Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-cart',
  imports: [RouterLink],
  templateUrl: './cart.component.html',
  styleUrl: './cart.component.scss'
})
export class CartComponent implements OnInit {
  private readonly _cartService = inject(CartService);
  cartDetails: Cart | null = null;

  ngOnInit(): void {
    this.getCart();
  }

  getCart(): void {
    this._cartService.getCart().subscribe({
      next: (res) => {
        this.cartDetails = res;
      }
    });
  }

  removeItem(productId: string): void {
    this._cartService.removeSpecificItem(productId).subscribe({
      next: (res) => {
        this.cartDetails = res;
      }
    });
  }

  updateCount(productId: string, count: number): void {
    if (count < 1) {
      this.removeItem(productId);
      return;
    }

    this._cartService.updateCartProductQuantity(productId, count).subscribe({
      next: (res) => {
        this.cartDetails = res;
      }
    });
  }

  clearCart(): void {
    this._cartService.clearCart().subscribe({
      next: (res) => {
        if (res.message =="success") {
          this.cartDetails = null;
        }
      }
    });
  }
}