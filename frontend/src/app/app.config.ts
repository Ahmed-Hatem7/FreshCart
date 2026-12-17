import { ApplicationConfig, importProvidersFrom, provideZoneChangeDetection } from '@angular/core';
import { provideRouter } from '@angular/router';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { provideToastr } from 'ngx-toastr';
import { provideClientHydration, withEventReplay } from '@angular/platform-browser';
import { provideHttpClient, withFetch, withInterceptors } from '@angular/common/http';

import { routes } from './app.routes';
import { API_BASE_URL } from './token/api-token';
import { environment } from './environments/environment';
import { tokenInterceptor } from './core/interceptors/token.interceptor';
import { httperrorInterceptor } from './core/interceptors/httperror.interceptor';
import { loadingInterceptor } from './core/interceptors/loading.interceptor';

export const appConfig: ApplicationConfig = {
  providers: [
    // Coalesces multiple DOM events into a single change-detection pass for better runtime performance.
    provideZoneChangeDetection({ eventCoalescing: true }),
    provideRouter(routes),
    // Enables Angular SSR hydration and replays early user clicks made before JS finishes booting.
    provideClientHydration(withEventReplay()),
    // Registers the HTTP client using the Fetch API and executes interceptors in order:
    // 1. tokenInterceptor attaches the JWT header on outgoing requests.
    // 2. httperrorInterceptor catches HTTP errors and displays a toast.
    // 3. loadingInterceptor manages the global loading spinner.
    provideHttpClient(
      withFetch(),
      withInterceptors([tokenInterceptor, httperrorInterceptor, loadingInterceptor])
    ),
    importProvidersFrom([BrowserAnimationsModule]),
    provideToastr(),
    // Single source of truth for the backend URL — injected into all services via API_BASE_URL.
    { provide: API_BASE_URL, useValue: environment.baseURL }
  ]
};
