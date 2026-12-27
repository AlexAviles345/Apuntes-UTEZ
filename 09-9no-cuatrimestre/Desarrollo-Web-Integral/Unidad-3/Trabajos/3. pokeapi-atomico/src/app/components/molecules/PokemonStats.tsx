import { Pokemon } from "@/app/types/pokemon";

interface Props {
  pokemon: Pokemon;
}

export default function PokemonStats({
  pokemon,
}: Props) {
  return (
    <div className="grid grid-cols-2 gap-4 rounded-lg bg-gray-50 p-4">
      <div>
        <p className="text-sm text-gray-500">Altura</p>
        <p className="font-semibold">
          {pokemon.height / 10} m
        </p>
      </div>

      <div>
        <p className="text-sm text-gray-500">Peso</p>
        <p className="font-semibold">
          {pokemon.weight / 10} kg
        </p>
      </div>

      <div>
        <p className="text-sm text-gray-500">
          Experiencia Base
        </p>
        <p className="font-semibold">
          {pokemon.base_experience}
        </p>
      </div>
    </div>
  );
}