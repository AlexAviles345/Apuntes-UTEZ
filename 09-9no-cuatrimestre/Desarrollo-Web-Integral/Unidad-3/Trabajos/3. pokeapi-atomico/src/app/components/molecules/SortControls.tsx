import SortSelect from "../atoms/SortSelect";
import { SortOption } from "@/app/types/sort";

interface Props {
  value: SortOption;
  onChange: (value: SortOption) => void;
}

export default function SortControls({
  value,
  onChange,
}: Props) {
  return <SortSelect value={value} onChange={onChange} />;
}