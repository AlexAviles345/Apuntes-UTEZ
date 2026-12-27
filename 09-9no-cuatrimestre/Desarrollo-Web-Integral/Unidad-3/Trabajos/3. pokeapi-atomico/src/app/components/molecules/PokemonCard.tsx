import Link from "next/link";
import PokemonImage from "../atoms/PokemonImage";
import PokemonNumber from "../atoms/PokemonNumber";
import { PokemonListItem } from "@/app/types/pokemon";

interface Props {
  pokemon: PokemonListItem;
}

export default function PokemonCard({
  pokemon,
}: Props) {
  return (
    <Link
      href={`/pokemon/${pokemon.id}`}
      className="rounded-xl bg-white p-4 shadow-sm transition hover:shadow-md"
    >
      <PokemonImage
        src={pokemon.image}
        alt={pokemon.name}
      />

      <h2 className="mt-4 text-center text-base font-semibold capitalize">
        {pokemon.name}
      </h2>

      <div className="mt-3 flex justify-center">
        <PokemonNumber id={pokemon.id} />
      </div>
    </Link>
  );
}