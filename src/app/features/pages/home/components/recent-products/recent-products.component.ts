import { Component, inject, OnInit } from '@angular/core';
import { ProductService } from '../../../../../shared/services/product/product.service';
import { subscribe } from 'diagnostics_channel';
import { product } from '../../../../../shared/interfaces/product';
import { ProductItemComponent } from '../../../../../shared/components/ui/product-item/product-item.component';

@Component({
  selector: 'app-recent-products',
  imports: [ProductItemComponent],
  templateUrl: './recent-products.component.html',
  styleUrl: './recent-products.component.scss'
})
export class RecentProductsComponent implements OnInit{

  private readonly _productservice = inject(ProductService)

  products!:product[]

  ngOnInit(): void {
    this.getProducts()
  }
  getProducts(){
    this._productservice.getProducts().subscribe({
      next: (res)=>{
        console.log(res.data)
        this.products=res.data
      },
      error:(err)=>{
        console.log(err)
      },
      complete(){
        console.log("Complete")
      }
    })
  }

}
