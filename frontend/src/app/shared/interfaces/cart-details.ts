import { Brand } from './brand';
import { Category, Subcategory } from './category';

// Top-level Cart payload returned by GET/POST/PUT/DELETE item endpoints on /api/v1/cart.
export interface Cart {
  status?: string;
  message?: string;
  numOfCartItems: number;
  cartId: string;
  data: CartData;
}

// Server-computed cart contents and total price (never trusted from client input).
export interface CartData {
  id: string;
  products: CartProductItem[];
  totalCartPrice: number;
}

// A single line item inside the user's cart (`price` is the product's unit price).
export interface CartProductItem {
  id: string;
  count: number;
  price: number;
  product: CartProductSummary;
}

// Lightweight product projection embedded in cart line items,
// reusing the canonical Category, Brand, and Subcategory interfaces.
export interface CartProductSummary {
  id: string;
  title: string;
  quantity: number;
  imageCover: string;
  category: Category;
  brand: Brand;
  subcategory: Subcategory[];
  ratingsAverage: number;
}
