import { useState } from 'react'
import { useForm } from 'react-hook-form'
import * as yup from 'yup'
import { yupResolver } from '@hookform/resolvers/yup'

export default function Form() {

    const schema = yup.object().shape({ // Se hace una declaracion de que es lo que se quiere
        name: yup.string().required("El nombre es requerido"),
        email: yup.string().required("El correo es requerido").email("Formato de email incorrecto"),
        age: yup.number().required("La edad es requerida")
            .integer("Debes de ingresar un numero entero")
            .min(18, "La edad minima debe ser 18")
            .typeError(""),
        pass: yup.string().required("La contraseña es requerida")
            .min(4, "Debe de tener al menos 4 caracteres")
            .max(10, "Maximo 10 caracteres"),
        confirmPass: yup.string().oneOf([yup.ref("pass"), null], "La contraseña debe de coincidir")
    })

    const { register, handleSubmit, formState: {errors}} = useForm({ // formState es para mostrar los errores
        resolver: yupResolver(schema)
    })

    function onSubmit(data){
        console.log("Hola")
        console.log(data)
        // Aqui ya se puede hacer un redireccionamiento
    }

  return (
    <div>
        <form onSubmit={handleSubmit(onSubmit)}>
            <input type="text" placeholder='Nombre completo' {...register("name")}/> {/* Agrega cada dato como un objeto */}
            <p>{errors.name?.message}</p> {/* Optional chaining, lo del signo ? */}
            <input type="text" placeholder='email' {...register("email")}/>
            <p>{errors.email?.message}</p>
            <input type="number" placeholder='edad' {...register("age")}/>
            <p>{errors.age?.message}</p>
            <input type="password" placeholder='Ingresa la contraseña' {...register("pass")}/>
            <p>{errors.pass?.message}</p>
            <input type="password" placeholder='Debe de coincidir la contraseña' {...register("confirmPass")}/>
            <p>{errors.confirmPass?.message}</p>
            <input type="submit" />
        </form>
    </div>
  )
}
