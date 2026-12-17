import { Component, DestroyRef, inject, OnInit } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { AuthService } from '../../../core/services/auth/auth.service';
import { Order, OrderItem } from '../../../shared/interfaces/order';
import { OrdersService } from '../../../shared/services/orders/orders.service';

@Component({
  selector: 'app-orders',
  imports: [],
  templateUrl: './orders.component.html',
  styleUrl: './orders.component.scss'
})
export class OrdersComponent implements OnInit {
  private readonly _authService = inject(AuthService);
  private readonly _ordersService = inject(OrdersService);
  private readonly _destroyRef = inject(DestroyRef);

  allOrders: Order[] = [];
  cartItems: OrderItem[] = [];
  showModal: boolean = false;

  ngOnInit(): void {
    this.getUserID();
  }

  // Waits for AuthService.userData to emit a non-null decoded JWT (guards against
  // BehaviorSubject's initial null value), then fetches this user's orders.
  getUserID(): void {
    this._authService.userData
      .pipe(takeUntilDestroyed(this._destroyRef))
      .subscribe((user) => {
        if (user?.id) {
          this.getuserOrders(user.id);
        }
      });
  }

  // GET /api/v1/orders/user/{userId} returns an unwrapped Order[] array.
  getuserOrders(id: string): void {
    this._ordersService.getUserOrders(id).subscribe({
      next: (res) => {
        this.allOrders = res;
      }
    });
  }

  // Opens the line-items modal for the selected order row.
  openModal(index: number): void {
    this.cartItems = this.allOrders[index]?.cartItems ?? [];
    this.showModal = true;
  }

  // Closes the modal (triggered by the X button or clicking the dark backdrop).
  closeModal(): void {
    this.showModal = false;
  }
}
