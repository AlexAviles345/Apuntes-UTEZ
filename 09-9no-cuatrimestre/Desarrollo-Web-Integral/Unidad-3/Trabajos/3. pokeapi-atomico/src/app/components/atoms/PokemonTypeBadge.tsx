interface Props {
  type: string;
}

export default function PokemonTypeBadge({ type }: Props) {
  return (
    <span className="rounded-full bg-blue-100 px-3 py-1 text-sm font-medium text-blue-800 capitalize">
      {type}
    </span>
  );
}