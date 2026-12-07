import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { API_BASE_URL } from '../../../token/api-token';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class CartService {
  private readonly _httpClient = inject(HttpClient);
  private readonly _baseURL = inject(API_BASE_URL);

 

  addProductToCart(productId: string): Observable<any> {
    return this._httpClient.post(
      `${this._baseURL}/cart`,
      { productId }
    );
  }

  updateCartProductQuantity(productId: string, count: number): Observable<any> {
    return this._httpClient.put(
      `${this._baseURL}/cart/${productId}`,
      { count }
    );
  }

  getCart(): Observable<any> {
    return this._httpClient.get(`${this._baseURL}/cart`)}

  removeSpecificItem(productId: string): Observable<any> {
    return this._httpClient.delete(`${this._baseURL}/cart/${productId}`);
  }

  clearCart(): Observable<any> {
    return this._httpClient.delete(`${this._baseURL}/cart`,)
  }
}