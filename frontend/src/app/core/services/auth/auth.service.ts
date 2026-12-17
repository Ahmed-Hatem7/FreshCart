import { isPlatformBrowser } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { inject, Injectable, PLATFORM_ID } from '@angular/core';
import { Router } from '@angular/router';
import { jwtDecode } from 'jwt-decode';
import { BehaviorSubject, Observable } from 'rxjs';
import { API_BASE_URL } from '../../../token/api-token';
import {
  AuthResponse,
  DecodedToken,
  LoginRequest,
  RegisterRequest
} from '../../interfaces/authuser';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  // Reactive stream of the currently logged-in user's decoded JWT claims.
  // NavbarComponent and OrdersComponent subscribe to this to react to login/logout changes.
  userData = new BehaviorSubject<DecodedToken | null>(null);

  private readonly baseURL = inject(API_BASE_URL);
  private readonly _router = inject(Router);
  private readonly _httpClient = inject(HttpClient);
  private readonly _platformId = inject(PLATFORM_ID);

  // Creates a new user account via Spring Boot's public signup endpoint.
  registeruser(userInfo: RegisterRequest): Observable<AuthResponse> {
    return this._httpClient.post<AuthResponse>(`${this.baseURL}/auth/signup`, userInfo);
  }

  // Authenticates an existing user and returns `{ message, user, token }`.
  loginuser(userInfo: LoginRequest): Observable<AuthResponse> {
    return this._httpClient.post<AuthResponse>(`${this.baseURL}/auth/signin`, userInfo);
  }

  // Re-parses the token just saved to localStorage after login so subscribers update immediately.
  saveuser(): void {
    this.isloggedinuser();
  }

  /**
   * Restores the session from localStorage (browser-only for SSR safety),
   * verifies the JWT is structurally valid and not expired, and updates `userData`.
   */
  isloggedinuser(): boolean {
    if (!isPlatformBrowser(this._platformId)) {
      return false;
    }

    const token = localStorage.getItem('userToken');
    if (!token) {
      this.userData.next(null);
      return false;
    }

    try {
      const decoded = jwtDecode<DecodedToken>(token);
      // JWT `exp` is in seconds since epoch, whereas JS Date.now() is in milliseconds.
      const isExpired = decoded.exp !== undefined && decoded.exp * 1000 <= Date.now();
      if (isExpired) {
        localStorage.removeItem('userToken');
        this.userData.next(null);
        return false;
      }

      this.userData.next(decoded);
      return true;
    } catch {
      // If localStorage contains a corrupted/non-JWT string, clear it cleanly instead of crashing.
      localStorage.removeItem('userToken');
      this.userData.next(null);
      return false;
    }
  }

  // Clears the stored JWT, resets reactive auth state, and redirects to the login page.
  logoutuser(): void {
    if (isPlatformBrowser(this._platformId)) {
      localStorage.removeItem('userToken');
    }
    this.userData.next(null);
    this._router.navigate(['/auth/login']);
  }
}
