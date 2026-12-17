import { Brand } from './brand';
import { Category, Subcategory } from './category';

// Shipping form payload sent inside `{ shippingAddress }` to checkout endpoints.
export interface ShippingAddress {
  details: string;
  phone: string;
  city: string;
}

// Response returned by POST /api/v1/orders/checkout-session/{cartId} containing
// the Stripe-hosted Checkout URL that the browser redirects to.
export interface CheckoutSessionResponse {
  status: string;
  session: {
    url: string;
    successUrl?: string;
    cancelUrl?: string;
  };
}

// Immutable order snapshot returned by GET /api/v1/orders/user/{userId} and cash checkout.
export interface Order {
  id: string;
  taxPrice: number;
  shippingPrice: number;
  totalOrderPrice: number;
  paymentMethodType: string;
  isPaid: boolean;
  isDelivered: boolean;
  user: OrderUser;
  cartItems: OrderItem[];
  shippingAddress?: ShippingAddress;
  createdAt: string;
  updatedAt: string;
}

export interface OrderUser {
  id: string;
  name: string;
  email: string;
  phone: string;
}

export interface OrderItem {
  id: string;
  count: number;
  price: number;
  product: OrderProductSummary;
}

export interface OrderProductSummary {
  id: string;
  title: string;
  imageCover: string;
  ratingsAverage: number;
  ratingsQuantity: number;
  category: Category;
  brand: Brand;
  subcategory: Subcategory[];
}
