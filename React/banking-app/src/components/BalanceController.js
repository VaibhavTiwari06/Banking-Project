import React from "react";
import { useState } from "react";

function BalanceController({ dispatch }) {

    const [holderName, setHolderName] = useState("");
    const [accountNumber, setAccountNumber] = useState("");

    const handleChange = () => {
        dispatch({
            type: "changeAccountDetails",
            amount: 500,
            holderName: holderName,
            accountNumber: accountNumber,
            balance: 1000
        });
    };
    console.log(holderName, accountNumber);
    console.log("BalanceController rendered");
    return (
        <div>
            <input
                id="holderName"
                type="text"
                placeholder="Holder Name"
                value={holderName}
                onChange={(e) => setHolderName(e.target.value)}
            />
            <input
                id="accountNumber"
                type="text"
                placeholder="Account Number"
                value={accountNumber}
                onChange={(e) => setAccountNumber(e.target.value)}
            />
            <button onClick={handleChange}>Change Account Details</button>
        </div>
    );
}

export default BalanceController;