import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { API_BASE_URL } from '../../../token/api-token';

@Injectable({
  providedIn: 'root'
})
export class OrdersService {

  private readonly _httpClient=inject(HttpClient)
  private readonly _baseURL=inject(API_BASE_URL)
  

  constructor() { }

  createCashOrder(id:string, shippingadress:{details:string, phone:string,city:string}):Observable<any>{
    return this._httpClient.post(`${this._baseURL}/orders/${id}`,{shippingadress})
  }

  getAllOrders():Observable<any>{
    return this._httpClient.get(`${this._baseURL}/orders`)
  }

  getUserOrders(userID:string):Observable<any>{
    return this._httpClient.get(`${this._baseURL}/orders/user/${userID}`)
  }

  onlinePayment(id:string,shippingadress:{details:string, phone:string,city:string}):Observable<any>{
    return this._httpClient.post(`${this._baseURL}/orders/checkout-session/${id}?url=http://localhost:4200`,{shippingadress})

  }

}
