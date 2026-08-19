import {useState} from 'react'
import {Bank_Account} from '../../models/BankModel.jsx'
function CheckBalance() {
    function checkBalance() {
        let accountNum = document.getElementById("accountNumber").value;
        console.log("Checking balance for account number:", accountNum);
        let account = Bank_Account.getAccounts().find(acc => acc.getAccount_num() === accountNum);
        console.log("Account found:", account);
        if (account) {
          console.log(`Current balance for account ${accountNum}: ${account.getAccount_Balance()}`);
        } else {
          console.log("Account not found!");
        }
    }
    return (
        <div className="card">
          <h2>Check Balance</h2>
          <input id="accountNumber" type="number" placeholder="Account Number" />
          <button onClick={checkBalance}>Check Balance</button>
        </div>
    )
}

export default CheckBalance
