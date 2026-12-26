import React, { useState } from "react";

export default function ItemListComponent () {
    const [item, setItem] = useState([]);
    const [text, setText] = useState("");

    const guardarText = (event) => { 
        setText(event.target.value);
    }

    const handleUpdateList = () => {
        if(text !== ""){
            setItem([...item, text])
        }
    }

    return (
        <div>
            <h1>Listado de items:</h1>
            <input type="text" onChange={guardarText}></input>
            <button onClick={handleUpdateList}>Agregar Item</button>
            <ul>
                {
                    item.map(
                        (item, index) => (
                            <li key={index}>{item}</li>
                        )
                    )
                }
            </ul>
        </div>
    )
}
