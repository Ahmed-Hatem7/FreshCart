import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { BehaviorSubject, Observable } from 'rxjs';
import { Authuser, Loginuser } from '../../interfaces/authuser';
import { API_BASE_URL } from '../../../token/api-token';
import { jwtDecode } from 'jwt-decode'
import { Router } from '@angular/router';


@Injectable({
  providedIn: 'root'
})
export class AuthService {
  userData: BehaviorSubject<any> = new BehaviorSubject(null)
  baseURL = inject(API_BASE_URL)
  _router = inject(Router)
  _httpclient = inject(HttpClient)

  constructor() { }


  registeruser(userinfo: Authuser): Observable<any> {
    return this._httpclient.post(`${this.baseURL}/auth/signup`, userinfo)
  }
  loginuser(userinfo: Loginuser): Observable<any> {
    return this._httpclient.post(`${this.baseURL}/auth/signin`, userinfo)
  }

  saveuser() {
    if (localStorage.getItem("userToken")) {
      this.userData.next(jwtDecode(localStorage.getItem("userToken")!))
    }
  }

  isloggedinuser(): boolean {
    if (localStorage.getItem("userToken")) {
      this.userData.next(jwtDecode(localStorage.getItem("userToken")!))
      return true
    }
    else {
      return false
    }
  }

  logoutuser() {
    localStorage.removeItem("userToken")
    this.userData.next(null)
    this._router.navigate(['/auth/login'])
  }
}
