import { CommonModule } from '@angular/common';
import { Component, EventEmitter, Output, inject } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css',
})
export class LoginComponent {
  private readonly fb = inject(FormBuilder);

  @Output() loginSuccess = new EventEmitter<string>();

  form = this.fb.nonNullable.group({
    username: ['demo', Validators.required],
    password: ['demo123', Validators.required],
  });

  submit(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    const username = this.form.controls.username.value.trim();
    const password = this.form.controls.password.value.trim();

    if (username === 'demo' && password === 'demo123') {
      this.loginSuccess.emit(username);
    } else {
      alert('Invalid credentials');
    }
  }
}
