import { Account } from '../models/account.js';

export class AccountService {
  private accounts: Account[] = [
    { id: '101', accountHolder: 'Vaibhav Tiwari', balance: 5000, type: 'savings' },
    { id: '102', accountHolder: 'Jane Doe', balance: 1200, type: 'checking' }
  ];

  public getAllAccounts(): Account[] {
    return this.accounts;
  }

  public getAccountById(id: string): Account | undefined {
    return this.accounts.find(acc => acc.id === id);
  }
}