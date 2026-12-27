import PokemonImage from "../atoms/PokemonImage";
import PokemonNumber from "../atoms/PokemonNumber";
import PokemonTypeBadge from "../atoms/PokemonTypeBadge";
import PokemonStats from "../molecules/PokemonStats";

export default function PokemonDetail({
  pokemon,
}: Props) {
  return (
    <section className="grid gap-8 rounded-xl bg-white p-6 shadow-sm md:grid-cols-2">
      <PokemonImage
        src={pokemon.image}
        alt={pokemon.name}
        height="h-80"
      />

      <div>
        <PokemonNumber id={pokemon.id} />

        <h1 className="mb-4 mt-2 text-3xl font-bold capitalize">
          {pokemon.name}
        </h1>

        <div className="mb-6 flex gap-2">
          {pokemon.types.map((type) => (
            <PokemonTypeBadge
              key={type}
              type={type}
            />
          ))}
        </div>

        <PokemonStats pokemon={pokemon} />
      </div>
    </section>
  );
}