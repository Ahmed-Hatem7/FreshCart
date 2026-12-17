import { Component, inject, OnInit } from '@angular/core';
import { FormBuilder, FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../../services/auth/auth.service';
import { Router } from '@angular/router';
import { Subscription } from 'rxjs';
import { ErrorMessageComponent } from '../../../shared/components/ui/error-message/error-message.component';
import { CustomInputComponent } from '../../../shared/components/ui/custom-input/custom-input.component';

@Component({
  selector: 'app-login',
  imports: [ReactiveFormsModule, ErrorMessageComponent, CustomInputComponent],
  templateUrl: './login.component.html',
  styleUrl: './login.component.scss'
})
export class LoginComponent implements OnInit {
  apiError: string = ''
  isCallingAPI: boolean = false
  subscription!: Subscription
  loginform!: FormGroup
  togglepassword: boolean = true

  _authservice = inject(AuthService)
  _router = inject(Router)

  ngOnInit(): void {
    this.initform()
  }

  initform() {
    this.loginform = new FormGroup({
      email: new FormControl(null, [Validators.required, Validators.email]),
      password: new FormControl(null, [Validators.required, Validators.pattern(/^[A-Z]\w{5,}$/)]),
    })

  }

  login() {

    console.log(this.loginform)
    if (this.loginform.invalid) {
      this.loginform.markAllAsTouched()
    }
    else {
      this.apiError = ''

      this.isCallingAPI = true
      if (this.subscription) this.subscription.unsubscribe()
      this.subscription = this._authservice.loginuser(this.loginform.value).subscribe({
        next: (res) => {
          console.log(res)
          this.isCallingAPI = false;
          localStorage.setItem("userToken", res.token)
          this._authservice.saveuser()

          this._router.navigate(['/home'])
        },
        error: (err) => {
          this.apiError = err?.error?.message ?? 'Unable to sign in. Please try again.';
          this.isCallingAPI = false;
        },
        complete() {
          console.log("Login Done!")

        }
      })
    }
  }

  passwordtoggle() {
    this.togglepassword = !this.togglepassword;

  }

  ngOnDestroy(): void {
    this.subscription?.unsubscribe();
  }

}
