import { Routes } from '@angular/router';
import { AuthLayoutComponent } from './core/layout/auth-layout/auth-layout.component';
import { authGuard } from './guards/auth/auth.guard';
import { loggedUserGuard } from './guards/auth/logged-user.guard';

export const routes: Routes = [
  {
    // Auth routes (register, login, forgot password) share AuthLayoutComponent.
    // Applying loggedUserGuard at the parent level ensures already-authenticated users
    // are redirected to /home instead of seeing any auth screen again.
    path: 'auth',
    component: AuthLayoutComponent,
    canActivate: [loggedUserGuard],
    children: [
      {
        path: '',
        loadComponent: () =>
          import('./core/pages/register/register.component').then((c) => c.RegisterComponent)
      },
      {
        path: 'login',
        loadComponent: () =>
          import('./core/pages/login/login.component').then((c) => c.LoginComponent)
      },
      {
        path: 'forget-password',
        loadComponent: () =>
          import('./core/pages/forget-password/forget-password.component').then(
            (c) => c.ForgetPasswordComponent
          )
      }
    ]
  },
  // Redirect root "/" to "/home". If the user is not logged in, authGuard on /home
  // automatically forwards them to /auth/login.
  { path: '', redirectTo: 'home', pathMatch: 'full' },

  // Protected e-commerce routes — all lazy-loaded for smaller initial bundle size
  // and guarded by authGuard so unauthenticated users cannot open them.
  {
    path: 'home',
    canActivate: [authGuard],
    loadComponent: () =>
      import('./features/pages/home/home.component').then((c) => c.HomeComponent)
  },
  {
    path: 'brands',
    canActivate: [authGuard],
    loadComponent: () =>
      import('./features/pages/brands/brands.component').then((c) => c.BrandsComponent)
  },
  {
    path: 'products',
    canActivate: [authGuard],
    loadComponent: () =>
      import('./features/pages/products/products.component').then((c) => c.ProductsComponent)
  },
  {
    path: 'categories',
    canActivate: [authGuard],
    loadComponent: () =>
      import('./features/pages/categories/categories.component').then((c) => c.CategoriesComponent)
  },
  {
    path: 'cart',
    canActivate: [authGuard],
    loadComponent: () =>
      import('./features/pages/cart/cart.component').then((c) => c.CartComponent)
  },
  {
    path: 'checkout/:cartId',
    canActivate: [authGuard],
    loadComponent: () =>
      import('./features/pages/checkout/checkout.component').then((c) => c.CheckoutComponent)
  },
  {
    path: 'productDetails/:id',
    canActivate: [authGuard],
    loadComponent: () =>
      import('./features/pages/product-details/product-details.component').then(
        (c) => c.ProductDetailsComponent
      )
  },
  {
    path: 'allorders',
    canActivate: [authGuard],
    loadComponent: () =>
      import('./features/pages/orders/orders.component').then((c) => c.OrdersComponent)
  },

  // Wildcard fallback for unknown URLs.
  {
    path: '**',
    loadComponent: () =>
      import('./core/pages/not-found/not-found.component').then((c) => c.NotFoundComponent)
  }
];
