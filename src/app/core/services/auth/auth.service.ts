import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Authuser, Loginuser } from '../../interfaces/authuser';
import { API_BASE_URL } from '../../../token/api-token';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  baseURL = inject(API_BASE_URL)

  constructor() { }
  _httpclient = inject(HttpClient)

  registeruser(userinfo: Authuser): Observable<any> {
    return this._httpclient.post(`${this.baseURL}/auth/signup`, userinfo)
  }
  loginuser(userinfo: Loginuser): Observable<any> {
    return this._httpclient.post('${this.baseURL}/auth/signin', userinfo)
  }


}
