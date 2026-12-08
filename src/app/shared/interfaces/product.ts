import { Brand } from './brand';
import { Category, Subcategory } from './category';

// Canonical Product DTO returned by GET /api/v1/products and GET /api/v1/products/{id}.
// PascalCase naming follows TypeScript conventions and maps directly to Spring Boot's ProductResponse record.
export interface Product {
  id: string;
  title: string;
  slug: string;
  description: string;
  quantity: number;
  sold: number;
  price: number;
  imageCover: string;
  images: string[];
  ratingsAverage: number;
  ratingsQuantity: number;
  category: Category;
  subcategory: Subcategory[];
  brand: Brand;
  createdAt?: string;
  updatedAt?: string;
}
