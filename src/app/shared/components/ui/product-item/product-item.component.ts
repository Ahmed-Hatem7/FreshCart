import { Component, EventEmitter, Input, input, Output, output } from '@angular/core';
import { product } from '../../../interfaces/product';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-product-item',
  imports: [RouterLink],
  templateUrl: './product-item.component.html',
  styleUrl: './product-item.component.scss'
})
export class ProductItemComponent {

  @Input() product!:product
  @Output() fireAddtoCart:EventEmitter<string> =new EventEmitter()

  handleAddtoCart(id:string){
    this.fireAddtoCart.emit(id)

  }




}
