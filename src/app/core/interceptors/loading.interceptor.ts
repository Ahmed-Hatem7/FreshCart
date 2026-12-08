import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { NgxSpinnerService } from 'ngx-spinner';
import { finalize } from 'rxjs';

// Tracks how many HTTP calls are currently in flight so concurrent requests
// (for example, Home loading categories and products at the same time)
// do not hide the spinner when the first one finishes while the second is still pending.
let activeRequests = 0;

export const loadingInterceptor: HttpInterceptorFn = (req, next) => {
  const spinner = inject(NgxSpinnerService);

  // Show the overlay only when transitioning from 0 -> 1 active requests.
  if (activeRequests === 0) {
    spinner.show();
  }
  activeRequests++;

  return next(req).pipe(
    // finalize runs on both success and error, guaranteeing the counter never gets stuck.
    finalize(() => {
      activeRequests = Math.max(0, activeRequests - 1);
      if (activeRequests === 0) {
        spinner.hide();
      }
    })
  );
};
