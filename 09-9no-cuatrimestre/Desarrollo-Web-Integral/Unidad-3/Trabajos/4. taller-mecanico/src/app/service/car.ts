import type {
  DeleteResponse,
  DrinkMutationResponse,
  DrinksResponse,
} from "../types/api";
import { ApiError } from "../types/api";
import type { Car, CarInput } from "../types/cars";
import {
  findByIdInStore,
  getAllFromStore,
  insertInStore,
  nextId,
  removeFromStore,
  searchByNameInStore,
  updateInStore,
} from "./Carstore";

const API_BASE = "https://api.local/Cars/v1";

/**
 * Capa de servicio que simula llamadas HTTP a una API REST.
 * Los métodos son async y devuelven el mismo formato que TheCarsDB.
 */
export const Carservice = {
  /** GET /Cars — equivalente a listar todos */
  async getAll(): Promise<DrinksResponse> {
    return request("GET", `${API_BASE}`);
  },

  /** GET /Cars/:id — equivalente a lookup.php?i= */
  async getById(id: string): Promise<DrinksResponse> {
    return request("GET", `${API_BASE}/${id}`);
  },

  /** GET /Cars/search?s= — equivalente a search.php?s= */
  async searchByName(owner: string): Promise<DrinksResponse> {
    return request("GET", `${API_BASE}/search`, { s: owner });
  },

  /** POST /Cars — crear carro */
  async create(input: CarInput): Promise<DrinkMutationResponse> {
    return request("POST", `${API_BASE}`, input);
  },

  /** PUT /Cars/:id — actualizar carro */
  async update(
    id: string,
    input: CarInput,
  ): Promise<DrinkMutationResponse> {
    return request("PUT", `${API_BASE}/${id}`, input);
  },

  /** DELETE /Cars/:id — eliminar carro */
  async delete(id: string): Promise<DeleteResponse> {
    return request("DELETE", `${API_BASE}/${id}`);
  },
};

type HttpMethod = "GET" | "POST" | "PUT" | "DELETE";

async function request<T>(
  method: HttpMethod,
  url: string,
  body?: CarInput | { s: string },
): Promise<T> {
  // Simula latencia de red
  await delay(80);

  if (method === "GET" && url === API_BASE) {
    return { drinks: getAllFromStore() } as T;
  }

  if (method === "GET" && url.startsWith(`${API_BASE}/search`)) {
    const query = (body as { s: string })?.s ?? "";
    const drinks = searchByNameInStore(query);
    return { drinks: drinks.length > 0 ? drinks : null } as T;
  }

  if (method === "GET" && url.startsWith(`${API_BASE}/`)) {
    const id = url.replace(`${API_BASE}/`, "");
    const drink = findByIdInStore(id);
    if (!drink) throw new ApiError(404, `Modelo con id ${id} no encontrado`);
    return { drinks: [drink] } as T;
  }

  if (method === "POST" && url === API_BASE) {
    const input = body as CarInput;
    validateInput(input);
    const drink: Car = { id: nextId(), ...input };
    insertInStore(drink);
    return { drinks: [drink] } as T;
  }

  if (method === "PUT" && url.startsWith(`${API_BASE}/`)) {
    const id = url.replace(`${API_BASE}/`, "");
    const input = body as CarInput;
    validateInput(input);
    const updated = updateInStore(id, { id, ...input });
    if (!updated) throw new ApiError(404, `Modelo con id ${id} no encontrado`);
    return { drinks: [updated] } as T;
  }

  if (method === "DELETE" && url.startsWith(`${API_BASE}/`)) {
    const id = url.replace(`${API_BASE}/`, "");
    const removed = removeFromStore(id);
    if (!removed) throw new ApiError(404, `Modelo con id ${id} no encontrado`);
    return { message: `Modelo ${id} eliminado correctamente` } as T;
  }

  throw new ApiError(500, "Ruta no implementada");
}

function validateInput(input: CarInput): void {
  if (!input.owner.trim()) {
    throw new ApiError(400, "El dueño es obligatorio");
  }
  if (!input.year.trim()) {
    throw new ApiError(400, "El año es obligatorio");
  }
}

function delay(ms: number): Promise<void> {
  return new Promise((resolve) => setTimeout(resolve, ms));
}
