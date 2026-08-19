import './Account.css'
import { useState } from 'react'
import CheckBalance from '../CheckBalance/CheckBalance.jsx'
import Withdraw from '../Withdraw/Withdraw.jsx'
import Transfer from '../Transation/Transfer.jsx'
import Deposite from '../Deposite/Deposite.jsx'
import CreateAccount from '../CreateAccount/CreateAccount.jsx'

function Account() {
  const [count, setCount] = useState(0)
  // const acc = null ;
  // if(acc === null){
  //   return (
  //     <div className="card">
  //       <h2>Account</h2>
  //       <CreateAccount />
  //     </div>
  //   )
  // }
  // else{
    return (
      <div className="card">
        <h2>Account</h2>
        <CheckBalance />
        <Withdraw />
        <Transfer />
        <Deposite />
      </div>
    )
  // }
}

export default Account
