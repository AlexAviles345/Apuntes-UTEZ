import { useState } from 'react'
import './App.css'
import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom'
import Home from './pages/Home'
import About from './pages/About'
import Profile from './pages/Profile'
import ErrorPage from './pages/ErrorPage'

function App() {

  return (
    <>
      <Router>
        <nav>
          <Link to="/">Home</Link>
          <Link to="/about">About</Link>
          <Link to="/profile">Profile</Link>
        </nav>
        <Routes>
          <Route path='/' element={<Home/>}></Route>
          <Route path='/about' element={<About/>}></Route>
          <Route path='/profile/:username' element={<Profile/>}></Route>
          <Route path='*' element={<ErrorPage/>}></Route>
        </Routes>
        <div>
          <h3>Este es un router de ejemplo</h3>
        </div>
      </Router>
    </>
  )
}

export default App
