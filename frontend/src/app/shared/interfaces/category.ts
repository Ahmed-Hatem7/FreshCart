// Canonical Category DTO shared across Product, Cart, and Order models.
// Uses standard SQL/JPA `id` (UUID serialized as string) instead of MongoDB's `_id`.
export interface Category {
  id: string;
  name: string;
  slug: string;
  image: string;
  createdAt?: string;
  updatedAt?: string;
}

// Subcategory nested under a parent Category via `categoryId`.
export interface Subcategory {
  id: string;
  name: string;
  slug: string;
  categoryId: string;
}
