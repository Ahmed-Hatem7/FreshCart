import { Component, inject, OnInit } from '@angular/core';
import { ProductService } from '../../../../../shared/services/product/product.service';
import { subscribe } from 'diagnostics_channel';
import { product } from '../../../../../shared/interfaces/product';
import { ProductItemComponent } from '../../../../../shared/components/ui/product-item/product-item.component';
import { CartService } from '../../../../../shared/services/cart/cart.service';
import { ToastrService } from 'ngx-toastr';

@Component({
  selector: 'app-recent-products',
  imports: [ProductItemComponent],
  templateUrl: './recent-products.component.html',
  styleUrl: './recent-products.component.scss'
})
export class RecentProductsComponent implements OnInit {

  private readonly _productservice = inject(ProductService)
  private readonly _cartService = inject(CartService)
  private readonly _toastr = inject(ToastrService)

  products!: product[]

  ngOnInit(): void {
    this.getProducts()
  }
  getProducts() {
    this._productservice.getProducts().subscribe({
      next: (res) => {
        console.log(res.data)
        this.products = res.data
      },
      error: (err) => {
        console.log(err)
      },
      complete() {
        console.log("Complete")
      }
    })
  }

  addtocart(id: string) {
    this._cartService.addProductToCart(id).subscribe({
      next: (res) => {
        console.log(res)
        this._toastr.success(res.message, 'Hii!');


      }
    })
  }

}
