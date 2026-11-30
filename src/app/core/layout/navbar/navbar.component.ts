import { Component, inject, OnInit } from '@angular/core';
import { RouterLink, RouterLinkActive } from '@angular/router';
import { AuthService } from '../../services/auth/auth.service';

@Component({
  selector: 'app-navbar',
  imports: [RouterLink, RouterLinkActive],
  templateUrl: './navbar.component.html',
  styleUrl: './navbar.component.scss'
})
export class NavbarComponent implements OnInit {
  _authService = inject(AuthService)
  isLoggedin: any
  constructor() {
  }

  ngOnInit(): void {
    this.checkloginstatus()
  }
  checkloginstatus() {
    this._authService.userData.subscribe({
      next: (res) => {
        this.isLoggedin = res
      }
    })

  }
  signOut(){
    this._authService.logoutuser()
  }
}


