import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';

import { API_BASE_URL } from '../../../token/api-token';

@Injectable({
  providedIn: 'root'
})
export class CategoryService {

  baseURL = inject(API_BASE_URL)

  constructor() { }

  _httpclient = inject(HttpClient)

  getAllCategories(): Observable<any> {
    return this._httpclient.get(`${this.baseURL}/categories`)
  }
}
