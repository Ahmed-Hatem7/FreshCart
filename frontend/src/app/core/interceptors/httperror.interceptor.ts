import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { ToastrService } from 'ngx-toastr';
import { catchError, throwError } from 'rxjs';

/**
 * Global HTTP error handler: surfaces backend error messages as error toasts
 * and rethrows the error so individual components can still stop spinners or show inline alerts.
 */
export const httperrorInterceptor: HttpInterceptorFn = (req, next) => {
  const toastr = inject(ToastrService);

  return next(req).pipe(
    catchError((err) => {
      // Spring Boot's @RestControllerAdvice returns `{ statusMsg: "fail", message: "..." }`.
      // Optional chaining prevents a crash when the backend is offline or returns a network error.
      const message = err?.error?.message ?? 'An unexpected error occurred';
      toastr.error(message, 'Error');

      // Use the factory form `() => err` (the old `throwError(err)` overload is deprecated in RxJS 7+).
      return throwError(() => err);
    })
  );
};
