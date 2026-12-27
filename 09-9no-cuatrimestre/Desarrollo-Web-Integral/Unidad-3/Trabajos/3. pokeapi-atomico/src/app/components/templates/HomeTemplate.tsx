import { PokemonGrid } from "../organisms/PokemonGrid";

interface Props {
  pokemons: PokemonListItem[];
}

export default function HomeTemplate({
  pokemons,
}: Props) {
  return (
    <main className="min-h-screen bg-gray-100 px-4 py-8">
      <div className="mx-auto max-w-7xl">
        <PokemonGrid pokemons={pokemons} />
      </div>
    </main>
  );
}