"use client";

import { useMemo, useState } from "react";
import { PokemonCard } from "../molecules/PokemonCard";
import { SortControls, SortOption } from "../molecules/SortControls";
import { PokemonListItem } from "../../types/pokemon";

interface Props {
  pokemons: PokemonListItem[];
}

export function PokemonGrid({ pokemons }: Props) {
  const [sort, setSort] = useState<SortOption>("id-asc");

  const sortedPokemons = useMemo(() => {
    return [...pokemons].sort((a, b) => {
      if (sort === "id-desc") return b.id - a.id;
      if (sort === "id-asc") return a.id - b.id;
      if (sort === "name-desc") return b.name.localeCompare(a.name);
      if (sort === "name-asc") return a.name.localeCompare(b.name);

      return 0;
    });
  }, [pokemons, sort]);

  return (
    <section>
      <div className="mb-6 flex flex-col gap-3 sm:flex-row sm:items-center sm:justify-between">
        <h1 className="text-2xl font-bold text-gray-900">
          Pokemones
        </h1>

        <SortControls value={sort} onChange={setSort} />
      </div>

      <div className="grid gap-5 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4">
        {sortedPokemons.map((pokemon) => (
          <PokemonCard key={pokemon.id} pokemon={pokemon} />
        ))}
      </div>
    </section>
  );
}