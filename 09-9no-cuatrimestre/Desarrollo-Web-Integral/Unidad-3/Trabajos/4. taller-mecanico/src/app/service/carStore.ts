import { INITIAL_Cars } from "../data/initialCars";
import type { Car } from "../types/cars";

/** Base de datos en memoria (simula el backend detrás de la API) */
let Cars: Car[] = [...INITIAL_Cars];

export function getAllFromStore(): Car[] {
  return [...Cars];
}

export function findByIdInStore(id: string): Car | undefined {
  return Cars.find((c) => c.id === id);
}

export function searchByNameInStore(query: string): Car[] {
  console.log(query)
  const term = query.trim().toLowerCase();
  if (!term) return getAllFromStore();
  return Cars.filter((c) => c.owner.toLowerCase().includes(term) === true);
}

export function insertInStore(Car: Car): Car {
  Cars = [...Cars, Car];
  return Car;
}

export function updateInStore(id: string, data: Car): Car | null {
  const index = Cars.findIndex((c) => c.id === id);
  if (index === -1) return null;
  Cars = Cars.map((c) => (c.id === id ? data : c));
  return data;
}

export function removeFromStore(id: string): boolean {
  const exists = Cars.some((c) => c.id === id);
  if (!exists) return false;
  Cars = Cars.filter((c) => c.id !== id);
  return true;
}

export function nextId(): string {
  const numericIds = Cars
    .map((c) => parseInt(c.id, 10) + 1)
    .filter((n) => !Number.isNaN(n));
  if (numericIds.length === 0) return "1";
  return String(Math.max(...numericIds));
}
