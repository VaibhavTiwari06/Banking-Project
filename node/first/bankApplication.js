class Account {
  constructor(accountNumber, balance) {
    this.#accountNumber = accountNumber;
    this.#balance = balance;
  }
  get accountNumber() {
    return this.#accountNumber;
  }
  get balance() {
    return this.#balance;
  }
  set balance(value) {
    this.#balance = value;
  }
  set accountNumber(value) {
    this.#accountNumber = value;
  }
}

class BankApplication {
  constructor() {
    this.#accounts = [];
  }
  createAccount(accountNumber, initialBalance) {
    const account = new Account(accountNumber, initialBalance);
    this.#accounts.push(account);
  }

  deleteAccount(accountNumber) {
    const index = this.#accounts.findIndex(acc => acc.accountNumber === accountNumber);
    if (index !== -1) {
      this.#accounts.splice(index, 1);
      return true;
    }
    return false;
  } 

  withdraw(accountNumber, amount) {
    const account = this.#accounts.find(acc => acc.accountNumber === accountNumber);
    if (account) {
      if (account.balance >= amount) {
        account.balance -= amount;
        return true;
      }
    }
    return false;
  }

  checkBalance(accountNumber) {
    const account = this.#accounts.find(acc => acc.accountNumber === accountNumber);
    return account ? account.balance : 0;
  } 

  deposit(accountNumber, amount) {
    const account = this.#accounts.find(acc => acc.accountNumber === accountNumber);
    if (account) {
      account.balance += amount;
      return true;
    }
    return false;
  }
}

export {BankApplication};