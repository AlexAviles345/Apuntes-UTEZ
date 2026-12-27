export type SortOption =
  | "id-asc"
  | "id-desc"
  | "name-asc"
  | "name-desc";

interface Props {
  value: SortOption;
  onChange: (value: SortOption) => void;
}

export function SortControls({ value, onChange }: Props) {
  return (
    <select
      value={value}
      onChange={(e) => onChange(e.target.value as SortOption)}
      className="rounded-lg border border-gray-300 bg-white px-4 py-2 text-sm"
    >
      <option value="id-asc">Número: menor a mayor</option>
      <option value="id-desc">Número: mayor a menor</option>
      <option value="name-asc">Nombre: A a Z</option>
      <option value="name-desc">Nombre: Z a A</option>
    </select>
  );
}