import BackLink from "../atoms/BackLink";
import PokemonDetail from "../organisms/PokemonDetail";

export default function PokemonDetailTemplate({
  pokemon,
}: Props) {
  return (
    <main className="min-h-screen bg-gray-100 px-4 py-8 sm:px-8">
      <div className="mx-auto max-w-5xl">
        <BackLink href="/">
          Volver a Pokemones
        </BackLink>

        <PokemonDetail pokemon={pokemon} />
      </div>
    </main>
  );
}