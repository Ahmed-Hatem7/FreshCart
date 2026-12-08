import { isPlatformBrowser } from '@angular/common';
import { HttpClient, HttpParams } from '@angular/common/http';
import { inject, Injectable, PLATFORM_ID } from '@angular/core';
import { Observable } from 'rxjs';
import { API_BASE_URL } from '../../../token/api-token';
import { ApiResponse } from '../../interfaces/api-response';
import {
  CheckoutSessionResponse,
  Order,
  ShippingAddress
} from '../../interfaces/order';

@Injectable({
  providedIn: 'root'
})
export class OrdersService {
  private readonly _httpClient = inject(HttpClient);
  private readonly _baseURL = inject(API_BASE_URL);
  private readonly _platformId = inject(PLATFORM_ID);

  // Converts the specified cart into a Cash-on-Delivery order and clears the cart server-side.
  createCashOrder(cartId: string, shippingAddress: ShippingAddress): Observable<ApiResponse<Order>> {
    return this._httpClient.post<ApiResponse<Order>>(`${this._baseURL}/orders/${cartId}`, {
      shippingAddress
    });
  }

  // Admin endpoint to list all orders across users.
  getAllOrders(): Observable<Order[]> {
    return this._httpClient.get<Order[]>(`${this._baseURL}/orders`);
  }

  // Fetches all orders belonging to a specific user (returns an unwrapped Order[] array).
  // Spring Boot verifies the requested userId matches the authenticated JWT user to prevent IDOR.
  getUserOrders(userId: string): Observable<Order[]> {
    return this._httpClient.get<Order[]>(`${this._baseURL}/orders/user/${userId}`);
  }

  /**
   * Asks Spring Boot to create a Stripe Checkout Session for the given cart.
   * Sends the current frontend origin as `?url=...` (SSR-safe) so Stripe knows where
   * to redirect on success (`/allorders`) or cancellation (`/cart`).
   */
  onlinePayment(
    cartId: string,
    shippingAddress: ShippingAddress
  ): Observable<CheckoutSessionResponse> {
    const origin = isPlatformBrowser(this._platformId)
      ? window.location.origin
      : 'http://localhost:4200';
    const params = new HttpParams().set('url', origin);

    return this._httpClient.post<CheckoutSessionResponse>(
      `${this._baseURL}/orders/checkout-session/${cartId}`,
      { shippingAddress },
      { params }
    );
  }
}
