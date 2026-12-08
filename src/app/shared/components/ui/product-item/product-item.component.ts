import { Component, EventEmitter, Input, Output } from '@angular/core';
import { RouterLink } from '@angular/router';
import { Product } from '../../../interfaces/product';

/**
 * Presentational ("dumb") card component for a single product.
 * Keeps HTTP logic out of the card by emitting the clicked product's `id`
 * up to the parent container (RecentProductsComponent / ProductDetailsComponent).
 */
@Component({
  selector: 'app-product-item',
  imports: [RouterLink],
  templateUrl: './product-item.component.html',
  styleUrl: './product-item.component.scss'
})
export class ProductItemComponent {
  @Input() product!: Product;
  @Output() fireAddtoCart: EventEmitter<string> = new EventEmitter();

  handleAddtoCart(id: string): void {
    this.fireAddtoCart.emit(id);
  }
}
