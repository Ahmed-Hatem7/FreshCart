import { Component, DestroyRef, inject, OnInit } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { ActivatedRoute } from '@angular/router';
import { CarouselModule, OwlOptions } from 'ngx-owl-carousel-o';
import { ToastrService } from 'ngx-toastr';
import { ProductItemComponent } from '../../../shared/components/ui/product-item/product-item.component';
import { Product } from '../../../shared/interfaces/product';
import { CartService } from '../../../shared/services/cart/cart.service';
import { ProductService } from '../../../shared/services/product/product.service';

@Component({
  selector: 'app-product-details',
  imports: [CarouselModule, ProductItemComponent],
  templateUrl: './product-details.component.html',
  styleUrl: './product-details.component.scss'
})
export class ProductDetailsComponent implements OnInit {
  private readonly _activatedRoute = inject(ActivatedRoute);
  private readonly _productService = inject(ProductService);
  private readonly _cartService = inject(CartService);
  private readonly _toastr = inject(ToastrService);
  private readonly _destroyRef = inject(DestroyRef);

  // Starts as null (instead of `{} as Product`) so the template's `@else if (productDetails)`
  // waits until data arrives instead of crashing on `productDetails.category.name`.
  productDetails: Product | null = null;
  relatedProducts: Product[] = [];
  APIError: string = '';
  isLoading: boolean = false;

  customOptions: OwlOptions = {
    loop: true,
    mouseDrag: true,
    touchDrag: false,
    pullDrag: false,
    dots: false,
    navSpeed: 700,
    navText: ['before', 'next'],
    responsive: {
      0: {
        items: 1
      }
    },
    nav: true
  };

  ngOnInit(): void {
    this.getid();
  }

  // Subscribes to paramMap (rather than snapshot) so clicking a Related Product
  // reloads details even though Angular reuses the same component instance.
  getid(): void {
    this._activatedRoute.paramMap
      .pipe(takeUntilDestroyed(this._destroyRef))
      .subscribe((params) => {
        const id = params.get('id');
        if (id) {
          this.getdetails(id);
        }
      });
  }

  // Loads the selected product, then chains a second call for products in the same category.
  getdetails(id: string): void {
    this.APIError = '';
    this._productService.getProductbyID(id).subscribe({
      next: (res) => {
        this.productDetails = res.data;
        if (this.productDetails.category?.id) {
          this.getRelatedProducts(this.productDetails.category.id);
        }
      },
      error: (err) => {
        this.APIError = err?.error?.message ?? 'Failed to load product';
      }
    });
  }

  // Calls GET /api/v1/products?categoryId=... to populate the "Related Products" section.
  getRelatedProducts(categoryId: string): void {
    this._productService.getProducts(categoryId).subscribe({
      next: (res) => {
        this.relatedProducts = res.data;
      }
    });
  }

  addtocart(id: string): void {
    this.isLoading = true;
    this._cartService.addProductToCart(id).subscribe({
      next: (res) => {
        this.isLoading = false;
        this._toastr.success(res.message ?? 'Product added to cart', 'Cart');
      },
      error: () => {
        this.isLoading = false;
      }
    });
  }
}
