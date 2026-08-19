import { Injectable } from '@angular/core';

import { Account } from '../models/account';
import { NotificationService } from './notification.service';

@Injectable({ providedIn: 'root' })
export class AccountService {
  private accounts: Account[] = [
    {
      id: 1,
      accountNumber: '100120230001',
      accountHolder: 'Asha Kumar',
      balance: 12500,
      accountType: 'Savings',
    },
    {
      id: 2,
      accountNumber: '100120230002',
      accountHolder: 'Ravi Singh',
      balance: 48000,
      accountType: 'Current',
    },
  ];

  constructor(private readonly notificationService: NotificationService) {}

  getAccounts(): Account[] {
    return this.accounts;
  }

  addAccount(account: Account): void {
    this.accounts = [account, ...this.accounts];
  }

  transferFunds(fromAccountNumber: string, toAccountNumber: string, amount: number): boolean {
    const sender = this.accounts.find((account) => account.accountNumber === fromAccountNumber);
    const receiver = this.accounts.find((account) => account.accountNumber === toAccountNumber);

    if (!sender || !receiver || sender.balance < amount || amount <= 0) {
      this.notificationService.addNotification('Transfer failed. Please check account details and balance.');
      return false;
    }

    sender.balance -= amount;
    receiver.balance += amount;
    this.notificationService.addNotification(`Transferred ₹${amount} from ${sender.accountHolder} to ${receiver.accountHolder}.`);
    return true;
  }

  withdrawFunds(accountNumber: string, amount: number): boolean {
    const account = this.accounts.find((item) => item.accountNumber === accountNumber);
    if (!account || account.balance < amount || amount <= 0) {
      this.notificationService.addNotification('Withdrawal failed. Insufficient balance.');
      return false;
    }

    account.balance -= amount;
    this.notificationService.addNotification(`Withdrew ₹${amount} from ${account.accountHolder}'s account.`);
    return true;
  }

  generateAccountNumber(): string {
    return `1001${Date.now().toString().slice(-6)}`;
  }
}
