import { Component, inject, OnInit } from '@angular/core';
import { ActivatedRoute, Params } from '@angular/router';
import { ProductService } from '../../../shared/services/product/product.service';
import { product } from '../../../shared/interfaces/product';
import { CarouselModule, OwlOptions } from 'ngx-owl-carousel-o';
import { ProductItemComponent } from '../../../shared/components/ui/product-item/product-item.component';
import { CartService } from '../../../shared/services/cart/cart.service';
import { ToastrService } from 'ngx-toastr';

@Component({
  selector: 'app-product-details',
  imports: [CarouselModule, ProductItemComponent],
  templateUrl: './product-details.component.html',
  styleUrl: './product-details.component.scss'
})
export class ProductDetailsComponent implements OnInit {
  private readonly _activatedRoute = inject(ActivatedRoute)
  private readonly _productService = inject(ProductService)
  private readonly _cartService=inject(CartService)
  private readonly _toastr=inject(ToastrService)
  productDeatils: product = {} as product
  relatedProducts!: product[]
  APIError!:string
  isLoading:boolean=false


  ngOnInit(): void {
    this.getid()
  }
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
  }


  getid() {
    this._activatedRoute.paramMap.subscribe({
      next: (res) => {
        const id = res.get('id');
        if (id) {
          this.getdetails(id)
        }
      }
    })

  }

  getdetails(id: string) {
    this._productService.getProductbyID(id).subscribe({
      next: (res) => {
        console.log(res)
        this.productDeatils = res.data
        this.getRelatedProducts(this.productDeatils.category._id)
      },
      error:(err)=>{
        console.log(err)
        this.APIError=err.error.message;
        ;
      }
  })
      }
      
   

  getRelatedProducts(categoryId: string) {
    this._productService.getProducts(categoryId).subscribe({
      next: (res) => {
        console.log(res)
        this.relatedProducts = res.data
      }
    })

  }
   addtocart(id:string){
    this.isLoading=true
    this._cartService.addProductToCart(id).subscribe({
      next:(res)=>{
        console.log(res)
        this.isLoading=false
        this._toastr.success(res.message, 'Hii!');
      },
      error: (err) => {
        console.log(err);
        this.isLoading = false;
      }
    })
  }


}
