import Image from "next/image";
import Link from "next/link";
import { PokemonListItem } from "../types/pokemon";

interface Props {
  pokemon: PokemonListItem;
}

export function PokemonCard({ pokemon }: Props) {
  return (
    <Link
      href={`/pokemon/${pokemon.id}`}
      className="rounded-xl bg-white p-4 shadow-sm transition hover:shadow-md"
    >
      <div className="relative mb-4 h-48 w-full bg-gray-50 rounded-lg">
        <Image
          src={pokemon.image}
          alt={pokemon.name}
          fill
          className="object-contain"
        />
      </div>

      <h2 className="line-clamp-2 text-base font-semibold text-gray-900 capitalize text-center">
        {pokemon.name}
      </h2>

      <div className="mt-3 flex items-center justify-center">
        <span className="text-sm text-gray-500 font-medium">
          Nº {pokemon.id}
        </span>
      </div>
    </Link>
  );
}