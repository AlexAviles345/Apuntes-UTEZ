import Image from "next/image";
import Link from "next/link";
import { getPokemonById } from "@/app/lib/pokemon";

interface Props {
  params: {
    id: string;
  };
}

export default async function PokemonDetailPage({ params }: Readonly<Props>) {
  const { id } = await params;
  const pokemon = await getPokemonById(id);

  return (
    <main className="min-h-screen bg-gray-100 px-4 py-8 sm:px-8">
      <div className="mx-auto max-w-5xl">
        <Link href="/" className="mb-6 inline-block text-sm text-gray-600">
          ← Volver a Pokemones
        </Link>

        <section className="grid gap-8 rounded-xl bg-white p-6 shadow-sm md:grid-cols-2">
          <div className="relative h-80 w-full">
            <Image
              src={pokemon.image}
              alt={pokemon.name}
              fill
              className="object-contain"
            />
          </div>

          <div>
            <p className="mb-2 text-sm text-gray-500 font-medium">
              Nº {pokemon.id}
            </p>

            <h1 className="mb-4 text-3xl font-bold text-gray-900 capitalize">
              {pokemon.name}
            </h1>

            <div className="mb-6 flex gap-2">
              {pokemon.types.map((type) => (
                <span
                  key={type}
                  className="rounded-full bg-blue-100 px-3 py-1 text-sm font-medium text-blue-800 capitalize"
                >
                  {type}
                </span>
              ))}
            </div>

            <div className="grid grid-cols-2 gap-4 rounded-lg bg-gray-50 p-4">
              <div>
                <p className="text-sm text-gray-500">Altura</p>
                <p className="font-semibold text-gray-900">{pokemon.height / 10} m</p>
              </div>
              <div>
                <p className="text-sm text-gray-500">Peso</p>
                <p className="font-semibold text-gray-900">{pokemon.weight / 10} kg</p>
              </div>
              <div>
                <p className="text-sm text-gray-500">Experiencia Base</p>
                <p className="font-semibold text-gray-900">{pokemon.base_experience}</p>
              </div>
            </div>
          </div>
        </section>
      </div>
    </main>
  );
}