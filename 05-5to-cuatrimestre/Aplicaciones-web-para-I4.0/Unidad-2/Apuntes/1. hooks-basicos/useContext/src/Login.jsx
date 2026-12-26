import React, { useContext } from 'react'
import { AppContext } from './App'

export default function Login() {
    const {setUsername} = useContext(AppContext)

  return (
    <div>
      <input type='text' 
      onChange={(event)=>setUsername(event.target.value)}>
      </input>
    </div>
  )
}
