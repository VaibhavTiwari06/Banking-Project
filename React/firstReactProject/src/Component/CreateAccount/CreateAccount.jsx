import { useState } from "react";
import { Act, Bank_Account } from "../../models/BankModel.jsx";
function CreateAccount() {

    const [accountNum, setAccountNum] = useState("");
    const [accountHolderName, setAccountHolderName] = useState("");
    const [accountBalance, setAccountBalance] = useState("");
    const [accountType, setAccountType] = useState("Savings");

    function create() {
        const newAccount = new Act();
        newAccount.setAccount_num(accountNum);
        newAccount.setAccount_Holder_Name(accountHolderName);
        newAccount.setAccount_Balance(accountBalance);
        newAccount.setAccount_Type(accountType);
        Bank_Account.setAccounts(newAccount);
        console.log("Account Created Successfully");
        console.log(Bank_Account.getAccounts());
        setAccountNum("");
        setAccountHolderName("");
        setAccountBalance("");
        setAccountType("Savings");
    }
    return (
        <div className="createAccount">
            <h2>Create Account</h2>
            <input
                type="number"
                placeholder="Account Number"
                value={accountNum}
                onChange={(e) => setAccountNum(e.target.value)}
            />
            <input
                type="text"
                placeholder="Account Holder Name"
                value={accountHolderName}
                onChange={(e) => setAccountHolderName(e.target.value)}
            />
            <input
                type="number"
                placeholder="Initial Balance"
                value={accountBalance}
                onChange={(e) => setAccountBalance(e.target.value)}
            />
            <select
                value={accountType}
                onChange={(e) => setAccountType(e.target.value)}
            >
                <option>Savings</option>
                <option>Current</option>
            </select>
            <button onClick={create}>
                Create Account
            </button>
        </div>

    );
}
export default CreateAccount;