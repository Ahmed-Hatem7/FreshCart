import { isPlatformBrowser } from '@angular/common';
import { HttpInterceptorFn } from '@angular/common/http';
import { inject, PLATFORM_ID } from '@angular/core';

/**
 * Attaches the stored JWT to outgoing HTTP requests using the standard
 * `Authorization: Bearer <token>` header expected by Spring Security.
 */
export const tokenInterceptor: HttpInterceptorFn = (req, next) => {
  const platformId = inject(PLATFORM_ID);

  // Guard localStorage access because Angular SSR also runs this interceptor on Node.js
  // where window/localStorage do not exist.
  if (isPlatformBrowser(platformId)) {
    const token = localStorage.getItem('userToken');

    // Only clone and attach the header when a real token exists so public endpoints
    // (/auth/signin, /auth/signup) never receive `Authorization: Bearer null`.
    if (token) {
      req = req.clone({
        setHeaders: {
          Authorization: `Bearer ${token}`
        }
      });
    }
  }

  return next(req);
};
