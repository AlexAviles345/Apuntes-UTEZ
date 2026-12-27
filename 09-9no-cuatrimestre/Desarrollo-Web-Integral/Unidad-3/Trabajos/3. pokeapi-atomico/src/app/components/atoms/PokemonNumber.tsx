interface Props {
  id: number;
}

export default function PokemonNumber({ id }: Props) {
  return (
    <span className="text-sm font-medium text-gray-500">
      Nº {id}
    </span>
  );
}