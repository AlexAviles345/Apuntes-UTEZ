import { DeleteIcon, EditIcon } from "../atoms/Icons";
import { IconButton } from "../atoms/IconButton";

interface RowActionsProps {
  onEdit: () => void;
  onDelete: () => void;
}

export function RowActions({ onEdit, onDelete }: RowActionsProps) {
  return (
    <div className="flex justify-end gap-0.5">
      <IconButton label="Editar carro" variant="danger" onClick={onEdit}>
        <EditIcon />
      </IconButton>
      <IconButton label="Eliminar carro" onClick={onDelete}>
        <DeleteIcon />
      </IconButton>
    </div>
  );
}
