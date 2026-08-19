import { CommonModule } from '@angular/common';
import { Component, EventEmitter, Output, inject } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';

import { Account } from '../../models/account';
import { AccountService } from '../../services/account.service';

@Component({
  selector: 'app-account-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './account-form.component.html',
  styleUrl: './account-form.component.css',
})
export class AccountFormComponent {
  private readonly fb = inject(FormBuilder);
  private readonly accountService = inject(AccountService);

  @Output() accountAdded = new EventEmitter<Account>();

  form = this.fb.nonNullable.group({
    accountHolder: ['', Validators.required],
    balance: [0, [Validators.required, Validators.min(0)]],
    accountType: ['Savings', Validators.required],
  });

  submit(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    const newAccount: Account = {
      id: Date.now(),
      accountNumber: this.accountService.generateAccountNumber(),
      accountHolder: this.form.controls.accountHolder.value.trim(),
      balance: this.form.controls.balance.value,
      accountType: this.form.controls.accountType.value,
    };

    this.accountService.addAccount(newAccount);
    this.accountAdded.emit(newAccount);
    this.form.reset({ accountHolder: '', balance: 0, accountType: 'Savings' });
  }
}
