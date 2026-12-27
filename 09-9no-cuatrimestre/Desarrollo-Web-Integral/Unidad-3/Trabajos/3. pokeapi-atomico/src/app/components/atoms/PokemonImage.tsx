import Image from "next/image";

interface Props {
  src: string;
  alt: string;
  height?: string;
}

export default function PokemonImage({
  src,
  alt,
  height = "h-48",
}: Props) {
  return (
    <div className={`relative w-full ${height} rounded-lg bg-gray-50`}>
      <Image
        src={src}
        alt={alt}
        fill
        className="object-contain"
      />
    </div>
  );
}