import { Component, DestroyRef, inject, OnInit } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { RouterLink, RouterLinkActive } from '@angular/router';
import { DecodedToken } from '../../interfaces/authuser';
import { AuthService } from '../../services/auth/auth.service';

@Component({
  selector: 'app-navbar',
  imports: [RouterLink, RouterLinkActive],
  templateUrl: './navbar.component.html',
  styleUrl: './navbar.component.scss'
})
export class NavbarComponent implements OnInit {
  private readonly _authService = inject(AuthService);
  // DestroyRef lets takeUntilDestroyed() automatically unsubscribe when the component is destroyed.
  private readonly _destroyRef = inject(DestroyRef);

  // Holds the decoded JWT claims when logged in, or null when logged out (drives @if in navbar HTML).
  isLoggedin: DecodedToken | null = null;

  ngOnInit(): void {
    // Subscribes to AuthService's BehaviorSubject so the navbar switches immediately on login/logout.
    this._authService.userData
      .pipe(takeUntilDestroyed(this._destroyRef))
      .subscribe((user) => {
        this.isLoggedin = user;
      });
  }

  signOut(): void {
    this._authService.logoutuser();
  }
}
