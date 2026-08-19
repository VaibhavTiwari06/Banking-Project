import React from "react";
import { useSelector, useDispatch } from "react-redux";
import BalanceController from "./components/BalanceController";

function App() {

    const balance = useSelector((state) => state.balance);
    
    const holderName = useSelector((state) => state.holderName);

    const accountNumber = useSelector((state) => state.accountNumber);

    // Get dispatch function
    const dispatch = useDispatch();

    return (
        <div>
          <p>Banking App</p>
            <h1>Current user: {holderName}</h1>
            <h2>Account Number: {accountNumber}</h2>
            <h2>Current Balance: ₹{balance}</h2>
            <BalanceController dispatch={dispatch} />
        </div>
    );
}

export default App;