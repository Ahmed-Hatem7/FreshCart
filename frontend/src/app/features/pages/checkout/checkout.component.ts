import { Component, inject, OnInit } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { CustomInputComponent } from '../../../shared/components/ui/custom-input/custom-input.component';
import { ErrorMessageComponent } from '../../../shared/components/ui/error-message/error-message.component';
import { OrdersService } from '../../../shared/services/orders/orders.service';

@Component({
  selector: 'app-checkout',
  imports: [ReactiveFormsModule, CustomInputComponent, ErrorMessageComponent],
  templateUrl: './checkout.component.html',
  styleUrl: './checkout.component.scss'
})
export class CheckoutComponent implements OnInit {
  private readonly _activatedRoute = inject(ActivatedRoute);
  private readonly _ordersService = inject(OrdersService);

  checkoutForm!: FormGroup;
  cartId!: string;

  ngOnInit(): void {
    this.getCartID();
    this.initform();
  }

  // Extracts `:cartId` from `/checkout/:cartId` passed by CartComponent's Continue button.
  getCartID(): void {
    this.cartId = this._activatedRoute.snapshot.params['cartId'];
  }

  // Builds the reactive shipping address form with client-side required validators.
  initform(): void {
    this.checkoutForm = new FormGroup({
      details: new FormControl(null, Validators.required),
      city: new FormControl(null, Validators.required),
      phone: new FormControl(null, Validators.required)
    });
  }

  // Validates the form before calling Spring Boot to create a Stripe Checkout Session,
  // then navigates the current tab to Stripe's hosted payment page (avoids popup blockers).
  Completeorder(): void {
    if (this.checkoutForm.invalid) {
      this.checkoutForm.markAllAsTouched();
      return;
    }

    this._ordersService.onlinePayment(this.cartId, this.checkoutForm.value).subscribe({
      next: (res) => {
        if (res.session?.url) {
          window.location.href = res.session.url;
        }
      }
    });
  }
}
