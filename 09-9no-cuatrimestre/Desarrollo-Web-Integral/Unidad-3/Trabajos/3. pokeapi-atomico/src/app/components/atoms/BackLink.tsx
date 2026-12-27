import Link from "next/link";

interface Props {
  href: string;
  children: React.ReactNode;
}

export default function BackLink({
  href,
  children,
}: Props) {
  return (
    <Link
      href={href}
      className="mb-6 inline-block text-sm text-gray-600"
    >
      ← {children}
    </Link>
  );
}