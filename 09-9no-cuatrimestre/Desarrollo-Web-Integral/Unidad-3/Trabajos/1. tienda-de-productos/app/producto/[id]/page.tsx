import axios from "axios";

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

async function obtenerProducto(id: string): Promise<Product> {
  const response = await axios.get(
    `https://fakestoreapi.com/products/${id}`
  );

  return response.data;
}

export default async function ProductDetail({
  params,
}: {
  params: Promise<{ id: string }>;
}) {
  const { id } = await params;

  const producto = await obtenerProducto(id);

  return (
    <div className="max-w-5xl mx-auto p-8">

      <div className="grid md:grid-cols-2 gap-8">

        <div>
          <img
            src={producto.image}
            alt={producto.title}
            className="w-full h-96 object-contain"
          />
        </div>

        <div>

          <h1 className="text-3xl font-bold mb-4">
            {producto.title}
          </h1>

          <p className="text-gray-500 mb-2">
            Categoría: {producto.category}
          </p>

          <p className="text-2xl font-bold text-green-600 mb-4">
            ${producto.price}
          </p>

          <p className="mb-4">
            {producto.description}
          </p>

          <div className="border rounded p-3">
            <p>
              Rating: ⭐ {producto.rating.rate}
            </p>

            <p>
              Reviews: {producto.rating.count}
            </p>
          </div>

        </div>

      </div>

    </div>
  );
}