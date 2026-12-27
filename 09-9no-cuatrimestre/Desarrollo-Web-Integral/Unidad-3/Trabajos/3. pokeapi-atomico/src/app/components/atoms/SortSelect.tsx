// components/SortSelect.tsx

export type SortOption =
  | "id-asc"
  | "id-desc"
  | "name-asc"
  | "name-desc";

interface SortSelectProps {
  value: SortOption;
  onChange: (value: SortOption) => void;
  className?: string;
}

const options: { value: SortOption; label: string }[] = [
  { value: "id-asc", label: "Número: menor a mayor" },
  { value: "id-desc", label: "Número: mayor a menor" },
  { value: "name-asc", label: "Nombre: A a Z" },
  { value: "name-desc", label: "Nombre: Z a A" },
];

export default function SortSelect({
  value,
  onChange,
  className = "",
}: SortSelectProps) {
  return (
    <select
      value={value}
      onChange={(e) => onChange(e.target.value as SortOption)}
      className={`rounded-lg border border-gray-300 bg-white px-4 py-2 text-sm ${className}`}
    >
      {options.map((option) => (
        <option key={option.value} value={option.value}>
          {option.label}
        </option>
      ))}
    </select>
  );
}