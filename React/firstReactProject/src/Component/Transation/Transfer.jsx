import React,{useState} from 'react'
import Bank_Account from '../../models/BankModel.jsx'
function Transfer() {
    function transfer() {
        fromAccountNum = document.getElementById("fromAccount").value;
        toAccountNum = document.getElementById("toAccount").value;
        amount = document.getElementById("amount").value;
        let fromAccount = Bank_Account.getAccounts().find(acc => acc.getAccount_num() === fromAccountNum);
        let toAccount = Bank_Account.getAccounts().find(acc => acc.getAccount_num() === toAccountNum);
        if (fromAccount && toAccount) {
          let fromBalance = fromAccount.getAccount_Balance();
          if (fromBalance >= amount) {
            fromAccount.setAccount_Balance(fromBalance - amount);
            toAccount.setAccount_Balance(toAccount.getAccount_Balance() + amount);
            console.log("Transfer successful!");
          } else {
            console.log("Insufficient funds!");
          }
        } else {
          console.log("One or both accounts not found!");
        }
    }
    return (
        <div className="card">
          <h2>Transfer Funds</h2>
          <input id="fromAccount" type="number" placeholder="From Account" />
          <input id="toAccount" type="number" placeholder="To Account" />
          <input id="amount" type="number" placeholder="Amount" />
          <button onClick={transfer}>Transfer</button>
        </div>
    )
}
export default Transfer