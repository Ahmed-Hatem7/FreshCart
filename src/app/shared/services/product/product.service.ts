import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { identity, Observable } from 'rxjs';
import { API_BASE_URL } from '../../../token/api-token';

@Injectable({
  providedIn: 'root'
})
export class ProductService {

  private readonly _httpclient = inject(HttpClient)
  private readonly baseURL = inject(API_BASE_URL)


  constructor() { }

  getProducts(categoryId?:string): Observable<any> {
    let url= categoryId ? `${this.baseURL}/products?category[in]=${categoryId}` : `${this.baseURL}/products`
    return this._httpclient.get(url)

  }

   getProductbyID(id:string): Observable<any> {
    return this._httpclient.get(`${this.baseURL}/products/${id}`)

  }
}
