import { afterNextRender, Component, inject, OnInit } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { NgxSpinnerComponent } from 'ngx-spinner';
import { FooterComponent } from './core/layout/footer/footer.component';
import { NavbarComponent } from './core/layout/navbar/navbar.component';
import { AuthService } from './core/services/auth/auth.service';
import { FlowbiteService } from './shared/services/flowbite.service';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, NavbarComponent, FooterComponent, NgxSpinnerComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.scss'
})
export class AppComponent implements OnInit {
  title = 'freshCart';
  private readonly _authService = inject(AuthService);
  private readonly _flowbiteService = inject(FlowbiteService);

  constructor() {
    // afterNextRender runs strictly in the browser (never on the SSR server),
    // making it safe to hydrate the user's JWT session from localStorage on app startup.
    afterNextRender(() => {
      this._authService.isloggedinuser();
    });
  }

  ngOnInit(): void {
    // Lazily initializes Flowbite UI behaviors (e.g., mobile navbar toggle) only in the browser.
    this._flowbiteService.loadFlowbite(() => {});
  }
}
