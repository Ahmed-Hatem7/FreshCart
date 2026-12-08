import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { API_BASE_URL } from '../../../token/api-token';
import { ApiListResponse } from '../../interfaces/api-response';
import { Category } from '../../interfaces/category';

@Injectable({
  providedIn: 'root'
})
export class CategoryService {
  private readonly baseURL = inject(API_BASE_URL);
  private readonly _httpClient = inject(HttpClient);

  // Fetches all product categories wrapped in `{ results, data }` for the home carousel & catalog.
  getAllCategories(): Observable<ApiListResponse<Category>> {
    return this._httpClient.get<ApiListResponse<Category>>(`${this.baseURL}/categories`);
  }
}
