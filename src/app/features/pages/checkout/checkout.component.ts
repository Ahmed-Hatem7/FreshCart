import { Component, inject, OnInit } from '@angular/core';
import { FormControl, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { CustomInputComponent } from '../../../shared/components/ui/custom-input/custom-input.component';
import { ErrorMessageComponent } from '../../../shared/components/ui/error-message/error-message.component';
import { OrdersService } from '../../../shared/services/orders/orders.service';

@Component({
  selector: 'app-checkout',
  imports: [ReactiveFormsModule,CustomInputComponent,ErrorMessageComponent],
  templateUrl: './checkout.component.html',
  styleUrl: './checkout.component.scss'
})
export class CheckoutComponent implements OnInit {

  private readonly _activatedRoute = inject(ActivatedRoute)
  _ordersService=inject(OrdersService)
  checkoutForm!:FormGroup
  cartId!:string

  ngOnInit(): void {
    this.getCartID()
    this.initform()

  }
  getCartID() {
    this.cartId = this._activatedRoute.snapshot.params['cartId']
  }

  initform(){
    this.checkoutForm=new FormGroup({
      details:new FormControl(null,Validators.required),
      city:new FormControl(null,Validators.required),
      phone:new FormControl(null,Validators.required)

    })

  }
  Completeorder(){
    this._ordersService.onlinePayment(this.cartId,this.checkoutForm.value).subscribe({
      next:(res)=>{
        console.log(res);
        open(res.session.url)
        

      }
    })



    // this._ordersService.createCashOrder(this.cartId,this.checkoutForm.value).subscribe({
    //   next:(res)=>{
    //     console.log(res);
        
    //   }
    // })

  }

}
