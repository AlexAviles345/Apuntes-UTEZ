export interface PokemonListItem {
  id: number;
  name: string;
  image: string;
  url: string;
}

export interface PokemonDetail {
  id: number;
  name: string;
  image: string;
  types: string[];
  height: number;
  weight: number;
  base_experience: number;
}