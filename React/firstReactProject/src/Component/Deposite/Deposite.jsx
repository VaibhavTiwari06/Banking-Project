import React,{useState} from 'react'
import Bank_Account from '../../models/BankModel.jsx'
function Deposite() {
    function deposit() {
        accountNum = document.getElementById("accountNumber").value;
        amount = document.getElementById("amount").value;
        let account = Bank_Account.getAccounts().find(acc => acc.getAccount_num() === accountNum);
        if (account) {
          let currentBalance = account.getAccount_Balance();
          account.setAccount_Balance(currentBalance + amount);
          console.log("Deposit successful!");
        } else {
          console.log("Account not found!");
        }
    }
    return (
        <div className="card">
          <h2>Deposit</h2>
          <input id="accountNumber" type="number" placeholder="Account Number" />
          <input id="amount" type="number" placeholder="Amount" />
          <button onClick={deposit}>Deposit</button>
        </div>
    )
}
export default Deposite