import React, { useState, useRef } from "react";

const CambiarColor = ({ }) => {
    // [GETTER, SETTER] = funcion(INICIALIZACION)
    const [color, setColor] = useState("black");
    const [red, setRed] = useState(false);

    const setColorRed = () => {
        if (!red) {
            setColor("red");
            setRed(true);
        }
    };

    const setColorBlue = () => {
        if (red) {
            setColor("blue");
            setRed(false);
        }
    };

    return (
        <div>
            <h1 style={{color}}>Cambia de color</h1>
            <button onClick={setColorRed} disabled={red}>ROJO</button>
            <button onClick={setColorBlue} disabled={!red}>AZUL</button>
        </div>
    );
};

export default CambiarColor;