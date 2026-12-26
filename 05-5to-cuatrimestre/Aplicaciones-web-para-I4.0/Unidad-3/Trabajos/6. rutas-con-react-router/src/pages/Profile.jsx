import React from 'react'
import { useNavigate, useParams } from 'react-router-dom'

function Profile() {
    let navigate = useNavigate()
    let { username } = useParams();
  return (
    <div>
        <h1>Este es la pagina de Profile {username}</h1>
        <button onClick={()=>{
            navigate("/about")
        }}> Ir a About </button>
    </div>
  )
}

export default Profile
