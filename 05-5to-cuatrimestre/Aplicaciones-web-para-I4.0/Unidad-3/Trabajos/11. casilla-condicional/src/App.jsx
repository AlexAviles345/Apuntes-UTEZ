import { useState } from 'react'
import './App.css'
import { useForm } from 'react-hook-form'

function App() {
 
  const {register, watch, handleSubmit} = useForm({
    defaultValues: {
      name: 'María'
    }
  })

  let showExtraInfo=watch('extraInfo', false)

  function onSubmit(data){
    console.log("Hi " + showExtraInfo)
  }

  // Investigar: yup.when
  return (
    <>
      <form onSubmit={handleSubmit(onSubmit)}>
        <input type="text" placeholder='Nombre...' {...register("name")}/>
        <input type="number" placeholder='Edad...' {...register("edad")}/>
        <label>
          Informacion Extra
        </label>
        <input type="checkbox" {...register("extraInfo")} />
          {showExtraInfo && <input type='text' placeholder='Telefono...' {...register("phone")}></input>}
        <input type='submit'/>
      </form>
    </>
  )
}

export default App
