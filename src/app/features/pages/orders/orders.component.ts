import { Component, inject, OnInit } from '@angular/core';
import { AuthService } from '../../../core/services/auth/auth.service';
import { log } from 'console';
import { OrdersService } from '../../../shared/services/orders/orders.service';
import { CartItem, Order } from '../../../shared/interfaces/order';

@Component({
  selector: 'app-orders',
  imports: [],
  templateUrl: './orders.component.html',
  styleUrl: './orders.component.scss'
})
export class OrdersComponent implements OnInit{

  _authService=inject(AuthService)
  _ordersService=inject(OrdersService)
  allOrders:Order[]=[]
  cartItems:CartItem[]=[]
  showModel:boolean=false

ngOnInit(): void {
  this.getUserID()
  
}



  getUserID(){
    this._authService.userData.subscribe({ 
      next:(res)=>{
        console.log(res);
        res.id && this.getuserOrders(res.id)
        
      }
    })
  }

  getuserOrders(id:string){
    this._ordersService.getUserOrders(id).subscribe({
      next:(res)=>{
        console.log(res);
        this.allOrders=res
      }
    })

  }

  opemModal(index:number){ 
    this.cartItems=this.allOrders[index].cartItems
    this.showModel=true

  }




}
