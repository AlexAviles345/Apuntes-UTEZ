import { useState, useTransition } from "react";

export default function Tabs() {
  const [tab, setTab] = useState("Inicio");
  const [isPending, startTransition] = useTransition();

  const handleTabChange = (newTab) => {
    startTransition(() => {
      setTab(newTab);
    });
  };

  return (
    <div style={{ padding: "20px", fontSize: "24px" }}>
      <div style={{ marginBottom: "20px" }}>
        <button
          onClick={() => handleTabChange("Inicio")}
          style={{ fontSize: "20px", padding: "10px", marginRight: "10px" }}
        >
          Inicio
        </button>
        <button
          onClick={() => handleTabChange("Perfil")}
          style={{ fontSize: "20px", padding: "10px", marginRight: "10px" }}
        >
          Perfil
        </button>
        <button
          onClick={() => handleTabChange("Configuración")}
          style={{ fontSize: "20px", padding: "10px" }}
        >
          Configuración
        </button>
      </div>

      {isPending && <p style={{ fontSize: "22px", color: "red" }}>Cargando...</p>}

      <div style={{ border: "2px solid black", padding: "20px", fontSize: "26px", borderRadius: "10px" }}>
        <h2>{tab}</h2>
        {tab === "Inicio" && <p>Bienvenido a la página de inicio.</p>}
        {tab === "Perfil" && <p>Esta es tu información de perfil.</p>}
        {tab === "Configuración" && <p>Aquí puedes cambiar tus preferencias.</p>}
      </div>
    </div>
  );
}
