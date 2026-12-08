// Request body for POST /api/v1/auth/signup.
export interface RegisterRequest {
  name: string;
  email: string;
  password: string;
  rePassword: string;
  phone: string;
}

// Request body for POST /api/v1/auth/signin.
export interface LoginRequest {
  email: string;
  password: string;
}

// Public user summary returned alongside the JWT (never includes passwordHash).
export interface AuthUser {
  id: string;
  name: string;
  email: string;
  role: string;
}

// Response body returned by both signup and signin endpoints.
export interface AuthResponse {
  message: string;
  user: AuthUser;
  token: string;
}

// Claims decoded from the JWT issued by Spring Boot's JwtService.
// `id` is used by OrdersComponent to fetch the logged-in user's order history,
// and `exp` (Unix seconds) lets AuthService detect and clear expired tokens.
export interface DecodedToken {
  id: string;
  sub: string;
  name: string;
  role: string;
  iat?: number;
  exp?: number;
}
