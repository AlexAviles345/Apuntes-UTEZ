export default function UserCard({ name, score, children }) {
  return (
    <div>
      <h2>Nombre: {name}</h2>
      <small>Puntos: {score}</small>
      {children}
    </div>
  )
}
