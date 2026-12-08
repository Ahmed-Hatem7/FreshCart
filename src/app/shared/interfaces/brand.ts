// Canonical Brand DTO extracted into its own file so Product, Cart, and Order
// all reuse a single definition instead of maintaining duplicate copies.
export interface Brand {
  id: string;
  name: string;
  slug: string;
  image: string;
}
