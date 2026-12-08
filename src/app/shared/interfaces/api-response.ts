// Generic wrapper matching Spring Boot's single-resource REST responses
// (e.g., GET /api/v1/products/{id} or POST /api/v1/orders/{cartId}).
export interface ApiResponse<T> {
  status?: string;
  message?: string;
  data: T;
}

// Generic wrapper matching Spring Boot's collection REST responses
// (e.g., GET /api/v1/products or GET /api/v1/categories).
export interface ApiListResponse<T> {
  results: number;
  data: T[];
}

// Simple confirmation response used by endpoints like DELETE /api/v1/cart.
export interface MessageResponse {
  message: string;
}
