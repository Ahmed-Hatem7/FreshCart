import { ApplicationConfig, importProvidersFrom, provideZoneChangeDetection } from '@angular/core';
import { provideRouter } from '@angular/router';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { provideToastr } from 'ngx-toastr';


import { routes } from './app.routes';
import { provideClientHydration, withEventReplay } from '@angular/platform-browser';
import { provideHttpClient, withFetch, withInterceptors } from '@angular/common/http';
import { API_BASE_URL } from './token/api-token';
import { tokenInterceptor } from './core/interceptors/token.interceptor';
import { httperrorInterceptor } from './core/interceptors/httperror.interceptor';
import { loadingInterceptor } from './core/interceptors/loading.interceptor';

export const appConfig: ApplicationConfig = {
  providers: [provideZoneChangeDetection({ eventCoalescing: true }), provideRouter(routes), provideClientHydration(withEventReplay()),
  provideHttpClient(withFetch(),withInterceptors([tokenInterceptor,httperrorInterceptor,loadingInterceptor])), importProvidersFrom([BrowserAnimationsModule]),provideToastr(), { provide: API_BASE_URL, useValue: `https://ecommerce.routemisr.com/api/v1` }
  ]
};
