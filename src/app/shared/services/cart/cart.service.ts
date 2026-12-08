import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { API_BASE_URL } from '../../../token/api-token';
import { MessageResponse } from '../../interfaces/api-response';
import { Cart } from '../../interfaces/cart-details';

/**
 * Manages the authenticated user's shopping cart.
 * Notice no userId is passed in any request: Spring Boot derives the owner
 * securely from the JWT in `Authorization: Bearer <token>`.
 */
@Injectable({
  providedIn: 'root'
})
export class CartService {
  private readonly _httpClient = inject(HttpClient);
  private readonly _baseURL = inject(API_BASE_URL);

  // Adds a product to the cart (or increments its quantity if already present).
  addProductToCart(productId: string): Observable<Cart> {
    return this._httpClient.post<Cart>(`${this._baseURL}/cart`, { productId });
  }

  // Sets an exact quantity for a product in the cart and returns the recalculated Cart.
  updateCartProductQuantity(productId: string, count: number): Observable<Cart> {
    return this._httpClient.put<Cart>(`${this._baseURL}/cart/${productId}`, { count });
  }

  // Loads the current user's active cart and recalculated totals.
  getCart(): Observable<Cart> {
    return this._httpClient.get<Cart>(`${this._baseURL}/cart`);
  }

  // Removes one product line item from the cart and returns the updated Cart.
  removeSpecificItem(productId: string): Observable<Cart> {
    return this._httpClient.delete<Cart>(`${this._baseURL}/cart/${productId}`);
  }

  // Empties all items from the user's cart; returns `{ message: "success" }`.
  clearCart(): Observable<MessageResponse> {
    return this._httpClient.delete<MessageResponse>(`${this._baseURL}/cart`);
  }
}
