import { Component, inject, OnInit } from '@angular/core';
import { ToastrService } from 'ngx-toastr';
import { ProductItemComponent } from '../../../../../shared/components/ui/product-item/product-item.component';
import { Product } from '../../../../../shared/interfaces/product';
import { CartService } from '../../../../../shared/services/cart/cart.service';
import { ProductService } from '../../../../../shared/services/product/product.service';

@Component({
  selector: 'app-recent-products',
  imports: [ProductItemComponent],
  templateUrl: './recent-products.component.html',
  styleUrl: './recent-products.component.scss'
})
export class RecentProductsComponent implements OnInit {
  private readonly _productService = inject(ProductService);
  private readonly _cartService = inject(CartService);
  private readonly _toastr = inject(ToastrService);

  // Initialized to an empty array so @for renders cleanly before the API responds.
  products: Product[] = [];

  ngOnInit(): void {
    this.getProducts();
  }

  // Loads the product list from GET /api/v1/products and extracts `res.data`.
  getProducts(): void {
    this._productService.getProducts().subscribe({
      next: (res) => {
        this.products = res.data;
      }
    });
  }

  // Handles the output event from child ProductItemComponent cards (smart/dumb component pattern).
  addtocart(id: string): void {
    this._cartService.addProductToCart(id).subscribe({
      next: (res) => {
        this._toastr.success(res.message ?? 'Product added to cart', 'Cart');
      }
    });
  }
}
