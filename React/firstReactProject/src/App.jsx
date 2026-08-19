import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from './assets/vite.svg'
import heroImg from './assets/hero.png'
import './App.css'
import Navbar from './Navbar/Navbar.jsx'
import Account from './Component/Account/Account.jsx'
function App() {
  const [count, setCount] = useState(0)
  function handleClick() {
    setCount(count + 1)
  }
  return (<>
    <Navbar/>
    <Account/>
    </>
  )
}

export default App
