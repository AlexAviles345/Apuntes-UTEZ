import { useState } from 'react'
import { FaBell } from 'react-icons/fa'

function NotificacionBar() {
  const [notifications, setNotifications] = useState([
    "Actualizacion de sistema",
    "Nuevo mensaje de Paquito",
    "Nuevo evento creado",
    "Recordatio de ir a comprar"
  ])

  return (
    <div>
        <header  className="bg-blue-300 text-green-200 p-4 flex justify-between items-center">
            <h1 className="text-xl font-bold">Barra de notificaciones</h1>
            <div className="relative">
                <FaBell className="text-2xl"></FaBell>
                {notifications.length > 0 && (
                    <span className="absolute -top-1 -right-1 bg-red-500 text-white rounded-full w-4 h-4 flex items-center justify-center text-xs font-bold">
                        {notifications.length}
                    </span>
                )}
            </div>
        </header>
    </div>
  )
}

export default NotificacionBar
