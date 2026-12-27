import { PokemonListItem, PokemonDetail } from "../types/pokemon";

const API_URL = "https://pokeapi.co/api/v2/pokemon";

export async function getPokemons(): Promise<PokemonListItem[]> {
  const res = await fetch(`${API_URL}?limit=20`);

  if (!res.ok) {
    throw new Error("Error al obtener pokemones");
  }

  const data = await res.json();
  
  // PokeAPI devuelve un objeto { results: [...] }, no un array directo.
  // Además, la lista no incluye la imagen ni el id, por lo que debemos extraerlos de la url.
  return data.results.map((p: any) => {
    const parts = p.url.split("/").filter(Boolean);
    const id = parseInt(parts[parts.length - 1]);
    return {
      id,
      name: p.name,
      url: p.url,
      image: `https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/${id}.png`
    };
  });
}

export async function getPokemonById(id: string): Promise<PokemonDetail> {
  const res = await fetch(`${API_URL}/${id}`);

  if (!res.ok) {
    throw new Error("Error al obtener el pokemon");
  }

  const data = await res.json();
  
  // PokeAPI devuelve los detalles anidados en diferentes propiedades (ej: data.sprites para la imagen)
  return {
    id: data.id,
    name: data.name,
    image: data.sprites.other["official-artwork"].front_default || data.sprites.front_default,
    types: data.types.map((t: any) => t.type.name),
    height: data.height,
    weight: data.weight,
    base_experience: data.base_experience,
  };
}