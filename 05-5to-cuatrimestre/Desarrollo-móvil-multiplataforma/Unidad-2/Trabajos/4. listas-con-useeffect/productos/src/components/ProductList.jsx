import React, { useState, useEffect } from "react";

const ProductList = () => {
    const [products, setProducts] = useState([]); // Lista de productos
    const [isLoading, setIsLoading] = useState(true); // Estado de carga

    // useEffect para cargar datos
    useEffect(() => {
        setTimeout(() => {
            // Simulamos una respuesta de API
            const fakeProducts = [
                { id: 1, name: "Manzana", descripcion: "Una manzanita", precio: "$10" },
                { id: 2, name: "Leche", descripcion: "Leche de vaca", precio: "$20" },
                { id: 3, name: "Sabritas", descripcion: "Unas papitas", precio: "$15" },
                { id: 4, name: "Carlos V", descripcion: "Un chocolate", precio: "$12" }
            ];
            setProducts(fakeProducts); // Guardamos los usuarios en el estado
            setIsLoading(false); // Desactivamos el estado de carga
        }, 2000); // Simulamos un retraso de 2 segundos
    }, []); // El array vacío significa que se ejecuta solo al montar el componente

    return (
        <div>
            <h1>Lista de Productos</h1>
            {isLoading ? <p>Cargando...</p> :
                <table border="1">
                    <thead>
                        <tr>
                            <th>Id</th>
                            <th>Producto</th>
                            <th>Descripción</th>
                            <th>Precio</th>
                        </tr>
                    </thead>
                    <tbody>
                        {products.map(product =>
                            <tr key={product.id}>
                                <td>{product.id}</td>
                                <td>{product.name}</td>
                                <td>{product.descripcion}</td>
                                <td>{product.precio}</td>
                            </tr>
                        )
                        }
                    </tbody>
                </table>
            }


        </div>
    );
};

export default ProductList;