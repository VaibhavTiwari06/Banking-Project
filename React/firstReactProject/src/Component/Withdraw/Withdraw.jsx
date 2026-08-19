import React,{useState} from 'react'
import Bank_Account from '../../models/BankModel.jsx'
function Withdraw() {

    function withdraw() {
        let account = Bank_Account.getAccounts().find(acc => acc.getAccount_num() === accountNum);
        if (account) {
          let currentBalance = account.getAccount_Balance();
          if (currentBalance >= amount) {
            account.setAccount_Balance(currentBalance - amount);
            console.log("Withdrawal successful!");
          } else {
            console.log("Insufficient funds!");
          }
        } else {
          console.log("Account not found!");
        }
    }
    return (
        <div className="card">
          <h2>Withdraw</h2>
          <input id="accountNumber" type="number" placeholder="Account Number" />
          <input id="amount" type="number" placeholder="Amount" />
          <button onClick={withdraw}>Withdraw</button>
        </div>
    )
}
export default Withdraw