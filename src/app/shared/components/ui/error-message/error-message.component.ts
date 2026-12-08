import { Component, Input } from '@angular/core';
import { AbstractControl } from '@angular/forms';

/**
 * Reusable validation alert box for Reactive Forms controls.
 * Displays field errors only after the user has interacted with (`touched`) the control.
 */
@Component({
  selector: 'app-error-message',
  imports: [],
  templateUrl: './error-message.component.html',
  styleUrl: './error-message.component.scss'
})
export class ErrorMessageComponent {
  @Input() namecontrol!: AbstractControl | null;

  // Customizable message for regex `Validators.pattern(...)` errors so fields like `phone`
  // can override the default password message instead of showing "password is not valid".
  @Input() patternMessage: string =
    'Password must start with an uppercase letter and be at least 6 characters';
}
