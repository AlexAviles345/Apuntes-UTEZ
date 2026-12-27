"use client";

import { useEffect, useState, type FormEvent } from "react";
import type { Car, CarInput } from "../../types/cars";
import { Button } from "../atoms/Button";
import { Input } from "../atoms/Input";
import { Select } from "../atoms/Select";
import { Textarea } from "../atoms/Textarea";
import { FormField } from "../molecules/FormField";

const EMPTY_FORM: CarInput = {
  owner: "",
  model: "",
  brand: "",
  year: "",
  details: "",
};

interface CarFormProps {
  Car: Car | null;
  onSubmit: (input: CarInput) => Promise<void>;
  onCancel: () => void;
}

export function CarForm({ Car, onSubmit, onCancel }: CarFormProps) {
  const [form, setForm] = useState<CarInput>(EMPTY_FORM);
  const [submitting, setSubmitting] = useState(false);

  useEffect(() => {
    if (Car) {
      setForm({
        owner: Car.owner,
        model: Car.model,
        brand: Car.brand,
        year: Car.year,
        details: Car.details,
      });
    } else {
      setForm(EMPTY_FORM);
    }
  }, [Car]);

  async function handleSubmit(e: FormEvent) {
    e.preventDefault();
    if (!form.owner.trim() || !form.year.trim()) return;
    setSubmitting(true);
    try {
      await onSubmit(form);
    } finally {
      setSubmitting(false);
    }
  }

  return (
    <form onSubmit={handleSubmit} className="space-y-4">
      <div className="grid gap-4 sm:grid-cols-2">
        <FormField label="Dueño">
          <Input
            type="text"
            required
            value={form.owner}
            onChange={(e) => setForm({ ...form, owner: e.target.value })}
            placeholder="Margarita"
          />
        </FormField>

        <FormField label="Modelo">
          <Input
            type="text"
            required
            value={form.model}
            onChange={(e) => setForm({ ...form, model: e.target.value })}
            placeholder="Modelo"
          />
        </FormField>

        <FormField label="Marca">
          <Input
            type="text"
            required
            value={form.brand}
            onChange={(e) => setForm({ ...form, brand: e.target.value })}
            placeholder="Marca"
          />
        </FormField>

        <FormField label="Año">
          <Input
            type="text"
            required
            value={form.year}
            onChange={(e) => setForm({ ...form, year: e.target.value })}
            placeholder="Copa de carro"
          />
        </FormField>

        <FormField label="Detalles" className="sm:col-span-2">
          <Textarea
            rows={3}
            value={form.details}
            onChange={(e) =>
              setForm({ ...form, details: e.target.value })
            }
            placeholder="Cómo preparar el carro..."
          />
        </FormField>
      </div>

      <div className="flex justify-end gap-2 border-t border-neutral-100 pt-4">
        <Button type="button" variant="ghost" disabled={submitting} onClick={onCancel}>
          Cancelar
        </Button>
        <Button type="submit" disabled={submitting}>
          {submitting ? "Guardando..." : Car ? "Guardar" : "Añadir"}
        </Button>
      </div>
    </form>
  );
}
