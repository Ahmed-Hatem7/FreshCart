import { afterNextRender, Component, inject, OnInit, PLATFORM_ID } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import {initFlowbite} from 'flowbite'
import { FlowbiteService } from './shared/services/flowbite.service';
import { NavbarComponent } from './core/layout/navbar/navbar.component';
import { FooterComponent } from './core/layout/footer/footer.component';
import { AuthService } from './core/services/auth/auth.service';
import { platform } from 'os';
import { NgxSpinnerComponent } from 'ngx-spinner';
@Component({
  selector: 'app-root',
  imports: [RouterOutlet, NavbarComponent, FooterComponent, NgxSpinnerComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.scss'
})


export class AppComponent implements OnInit {
  title = 'freshCart';
  _authService=inject(AuthService)

  _flowbiteservice= inject(FlowbiteService)
  constructor(){
     afterNextRender(()=>{
    this._authService.isloggedinuser()
    })
  }
  ngOnInit(): void {
    this._flowbiteservice.loadFlowbite((flowbite)=> {
      console.log('flowbite loaded', flowbite)
    });
    
  }

}

 