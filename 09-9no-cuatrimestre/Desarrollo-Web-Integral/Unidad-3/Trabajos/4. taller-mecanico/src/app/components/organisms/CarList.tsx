import type { Car } from "../../types/cars";
import { RowActions } from "../molecules/RowActions";

interface CarListProps {
  Cars: Car[];
  onEdit: (Car: Car) => void;
  onDelete: (Car: Car) => void;
}

export function CarList({ Cars, onEdit, onDelete }: CarListProps) {
  if (Cars.length === 0) {
    return (
      <div className="rounded-2xl border border-dashed border-neutral-200 bg-white px-8 py-16 text-center">
        <p className="text-sm text-neutral-500">No hay Carros todavía.</p>
        <p className="mt-1 text-sm text-neutral-400">
          Usa el botón &quot;Añadir carro&quot; para agregar uno.
        </p>
      </div>
    );
  }

  return (
    <div className="overflow-hidden rounded-2xl border border-neutral-200 bg-white">
      <table className="w-full text-left text-sm">
        <thead>
          <tr className="border-b border-neutral-100 bg-neutral-50/80">
            <th className="px-5 py-3 font-medium text-neutral-500">Modelo</th>
            <th className="hidden px-5 py-3 font-medium text-neutral-500 sm:table-cell">
              Modelo
            </th>
            <th className="hidden px-5 py-3 font-medium text-neutral-500 md:table-cell">
              Marca
            </th>
            <th className="hidden px-5 py-3 font-medium text-neutral-500 lg:table-cell">
              Año
            </th>
            <th className="w-20 px-5 py-3" aria-label="Acciones" />
          </tr>
        </thead>
        <tbody className="divide-y divide-neutral-100">
          {Cars.map((Car) => (
            <tr key={Car.id} className="transition hover:bg-neutral-50/60">
              <td className="px-5 py-4">
                <div>
                  <p className="font-medium text-neutral-900">{Car.owner}</p>
                  <p className="mt-0.5 truncate text-xs text-neutral-400 sm:hidden">
                    {Car.model}
                  </p>
                </div>
              </td>
              <td className="hidden px-5 py-4 text-neutral-600 sm:table-cell">
                {Car.model}
              </td>
              <td className="hidden px-5 py-4 text-neutral-600 md:table-cell">
                {Car.brand}
              </td>
              <td className="hidden px-5 py-4 text-neutral-600 lg:table-cell">
                {Car.year}
              </td>
              <td className="px-5 py-4">
                <RowActions
                  onEdit={() => onEdit(Car)}
                  onDelete={() => onDelete(Car)}
                />
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
