import { CommonModule } from '@angular/common';
import { Component, Input, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { Account } from '../../models/account';
import { AccountService } from '../../services/account.service';
import { NotificationService } from '../../services/notification.service';
import { SharedModule } from '../../shared.module';

@Component({
  selector: 'app-account-list',
  standalone: true,
  imports: [CommonModule, FormsModule, SharedModule],
  templateUrl: './account-list.component.html',
  styleUrl: './account-list.component.css',
})
export class AccountListComponent {
  private readonly accountService = inject(AccountService);
  private readonly notificationService = inject(NotificationService);

  @Input() accounts: Account[] = [];
  @Input() isLoggedIn = false;

  transferFrom = '';
  transferTo = '';
  transferAmount = 0;
  withdrawAccount = '';
  withdrawAmount = 0;

  transfer(): void {
    if (!this.transferFrom || !this.transferTo || !this.transferAmount) {
      return;
    }

    const success = this.accountService.transferFunds(this.transferFrom, this.transferTo, this.transferAmount);
    if (success) {
      this.accounts = this.accountService.getAccounts();
      this.transferFrom = '';
      this.transferTo = '';
      this.transferAmount = 0;
    }
  }

  withdraw(): void {
    if (!this.withdrawAccount || !this.withdrawAmount) {
      return;
    }

    const success = this.accountService.withdrawFunds(this.withdrawAccount, this.withdrawAmount);
    if (success) {
      this.accounts = this.accountService.getAccounts();
      this.withdrawAccount = '';
      this.withdrawAmount = 0;
    }
  }

  get notifications(): string[] {
    return this.notificationService.getNotifications();
  }
}
