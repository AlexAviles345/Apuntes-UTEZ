import React, { useState, useEffect } from "react";

const UserList = () => {
    const [users, setUsers] = useState([]); // Lista de usuarios
    const [isLoading, setIsLoading] = useState(true); // Estado de carga

    // useEffect para cargar datos
    useEffect(() => {
        setTimeout(() => {
            // Simulamos una respuesta de API
            const fakeUsers = [
                { id: 1, name: "Juan Pérez" },
                { id: 2, name: "Ana Gómez" },
                { id: 3, name: "Luis Martínez" },
            ];
            setUsers(fakeUsers); // Guardamos los usuarios en el estado
            setIsLoading(false); // Desactivamos el estado de carga
        }, 2000); // Simulamos un retraso de 2 segundos
    }, []); // El array vacío significa que se ejecuta solo al montar el componente

    return (
        <div>
            <h1>Lista de Usuarios</h1>
            {isLoading ? <p>Cargando...</p> : <ul>{users.map(user => <li key={user.id}>{user.name}</li>)}</ul>}
        </div>
    );
};

export default UserList;