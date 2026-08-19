import { createStore } from "redux";

// Initial state
const currAccount = {
    holderName: "Vaibhav Tiwari",
    accountNumber: "1234567890",
    balance: 1000
};

// Reducer
function bankReducer(state = currAccount, action) {

    switch (action.type) {

        case "changeAccountDetails":
            return {
                ...state,
                holderName: action.holderName,
                accountNumber: action.accountNumber,
                balance: action.balance
            };

        default:
            return state;
    }
}

// Create Redux store
const store = createStore(bankReducer);

export default store;