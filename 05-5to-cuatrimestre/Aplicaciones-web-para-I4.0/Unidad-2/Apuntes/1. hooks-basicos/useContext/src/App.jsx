import { createContext, useState } from 'react'
import './App.css'
import Login from './Login'
import User from './User'

export const AppContext = createContext(null)

function App() {
  const [username, setUsername] = useState("Alex")

  return (
    <AppContext.Provider value={{username, setUsername}}>
      <div>
        <Login />
        <User />
      </div>
    </AppContext.Provider>
  )
}

export default App
