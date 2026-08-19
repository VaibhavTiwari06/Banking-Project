export class Act {

    #accountNum = 0;
    #accountHolderName = "";
    #accountBalance = 0;
    #accountType = "";

    getAccount_num() {
        return this.#accountNum;
    }

    getAccount_Holder_Name() {
        return this.#accountHolderName;
    }

    getAccount_Balance() {
        return this.#accountBalance;
    }

    getAccount_Type() {
        return this.#accountType;
    }

    setAccount_num(accountNum) {
        this.#accountNum = Number(accountNum);
    }

    setAccount_Holder_Name(name) {
        this.#accountHolderName = name;
    }

    setAccount_Balance(balance) {
        this.#accountBalance = Number(balance);
    }

    setAccount_Type(type) {
        this.#accountType = type;
    }

}

export class Bank_Account {

    static #accounts = [];

    static setAccounts(account) {
        this.#accounts.push(account);
    }

    static getAccounts() {
        return this.#accounts;
    }

}