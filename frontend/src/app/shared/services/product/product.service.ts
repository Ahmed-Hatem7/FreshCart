import { HttpClient, HttpParams } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { API_BASE_URL } from '../../../token/api-token';
import { ApiListResponse, ApiResponse } from '../../interfaces/api-response';
import { Product } from '../../interfaces/product';

@Injectable({
  providedIn: 'root'
})
export class ProductService {
  private readonly _httpClient = inject(HttpClient);
  private readonly baseURL = inject(API_BASE_URL);

  /**
   * Fetches all products, or filters by category when `categoryId` is provided
   * (used by ProductDetailsComponent to load "Related Products").
   * Uses HttpParams (`?categoryId=...`) so Spring MVC binds it cleanly via `@RequestParam(required = false)`.
   */
  getProducts(categoryId?: string): Observable<ApiListResponse<Product>> {
    let params = new HttpParams();
    if (categoryId) {
      params = params.set('categoryId', categoryId);
    }
    return this._httpClient.get<ApiListResponse<Product>>(`${this.baseURL}/products`, { params });
  }

  // Fetches a single product by its UUID for the Product Details page.
  getProductbyID(id: string): Observable<ApiResponse<Product>> {
    return this._httpClient.get<ApiResponse<Product>>(`${this.baseURL}/products/${id}`);
  }
}
