import { CommonModule } from '@angular/common';
import { Component, inject, signal } from '@angular/core';

import { AccountFormComponent } from './components/account-form/account-form.component';
import { AccountListComponent } from './components/account-list/account-list.component';
import { LoginComponent } from './components/login/login.component';
import { Account } from './models/account';
import { AccountService } from './services/account.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, AccountFormComponent, AccountListComponent, LoginComponent],
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class App {
  protected readonly title = signal('bank-management');
  private readonly accountService = inject(AccountService);

  accounts: Account[] = [];
  isLoggedIn = false;
  showLogin = false;

  constructor() {
    this.accounts = this.accountService.getAccounts();
  }

  toggleLogin(): void {
    this.showLogin = true;
    this.isLoggedIn = false;
  }

  onLoginSuccess(username: string): void {
    this.isLoggedIn = true;
    this.showLogin = false;
  }

  onAccountAdded(account: Account): void {
    this.accounts = [account, ...this.accounts];
  }
}
