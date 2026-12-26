import { useRef, useState } from 'react'
import './App.css'

function App() {
  const inputRef = useRef(null)

  const updateButton = () => {
    // inputRef.current.focus();
    inputRef.current.value = ""
  }

  return (
    <div>
      <h1>Form: </h1>
      <input type='text' placeholder='Example...' ref={inputRef}></input>
      <input type='text' placeholder='Example1' ></input>
      <input type='text' placeholder='Example2' ></input>
      <input type='text' placeholder='Example3' ></input>
      <input type='text' placeholder='Example4' ></input>
      <button onClick={updateButton}>Update</button>
    </div>
  )
}

export default App
