'use client'

import axios from "axios";
import Link from "next/link";
import { useEffect, useMemo, useState } from "react";

type Product = {
  id: number;
  title: string;
  price: number;
  description: string;
  category: string;
  image: string;
  rating: {
    rate: number;
    count: number;
  };
};

export default function Home() {
  const [productos, setProductos] = useState<Product[]>([]);
  const [orden, setOrden] = useState("");

  const obtenerProductos = async (): Promise<Product[]> => {
    const response = await axios.get(
      "https://fakestoreapi.com/products"
    );

    return response.data;
  };

  useEffect(() => {
    const cargarProductos = async () => {
      try {
        const datos = await obtenerProductos();
        setProductos(datos);
      } catch (error) {
        console.error(error);
      }
    };

    cargarProductos();
  }, []);

  const productosOrdenados = useMemo(() => {
    const copia = [...productos];

    switch (orden) {
      case "precio-asc":
        return copia.sort((a, b) => a.price - b.price);

      case "precio-desc":
        return copia.sort((a, b) => b.price - a.price);

      case "rating-asc":
        return copia.sort((a, b) => a.rating.rate - b.rating.rate);

      case "rating-desc":
        return copia.sort((a, b) => b.rating.rate - a.rating.rate);

      default:
        return copia;
    }
  }, [productos, orden]);

  return (
    <div className="p-8">

      <h1 className="text-3xl font-bold mb-6">
        Productos
      </h1>

      <div className="mb-6">
        <select
          value={orden}
          onChange={(e) => setOrden(e.target.value)}
          className="border p-2 rounded"
        >
          <option value="">Ordenar por...</option>
          <option value="precio-asc">
            Precio: menor a mayor
          </option>
          <option value="precio-desc">
            Precio: mayor a menor
          </option>
          <option value="rating-asc">
            Rating: menor a mayor
          </option>
          <option value="rating-desc">
            Rating: mayor a menor
          </option>
        </select>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-3 lg:grid-cols-4 gap-6">
        {productosOrdenados.map((producto) => (
          <div
            key={producto.id}
            className="border rounded-lg shadow-md p-4 bg-white"
          >
            <img
              src={producto.image}
              alt={producto.title}
              className="h-48 w-full object-contain mb-4"
            />

            <h2 className="font-semibold line-clamp-2">
              {producto.title}
            </h2>

            <p className="text-green-600 font-bold mt-2">
              ${producto.price}
            </p>

            <p className="text-gray-500 text-sm">
              {producto.category}
            </p>

            <p className="text-yellow-600">
              ⭐ {producto.rating.rate}
            </p>

            <Link href={`/producto/${producto.id}`}>
              <button className="mt-4 w-full bg-blue-600 text-white py-2 rounded hover:bg-blue-700">
                Ver detalle
              </button>
            </Link>
          </div>
        ))}
      </div>

    </div>
  );
}