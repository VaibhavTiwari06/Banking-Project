import './Navbar.css'
import { useState } from 'react'
function Navbar() {
  const [count, setCount] = useState(0)
  return (
    <div className="Navbar">
        <div className="logo">MyApp</div>
        <div className="contactUs">Contact Us</div>
    </div>
  )
}

export default Navbar
