import type { Metadata } from "next";
import { Geist, Geist_Mono } from "next/font/google";
import { CarsProvider } from "./context/CarsContext";
import "./globals.css";

const geistSans = Geist({
  variable: "--font-geist-sans",
  subsets: ["latin"],
});

const geistMono = Geist_Mono({
  variable: "--font-geist-mono",
  subsets: ["latin"],
});

export const metadata: Metadata = {
  title: "CRUD de Carros | TheCarsDB",
  description: "Gestión de Carros con estado en memoria, inspirado en TheCarsDB",
};

export default function RootLayout({
  children,
}: Readonly<{
  children: React.ReactNode;
}>) {
  return (
    <html
      lang="es"
      className={`${geistSans.variable} ${geistMono.variable} h-full antialiased`}
    >
      <body className="min-h-full flex flex-col">
        <CarsProvider>{children}</CarsProvider>
      </body>
    </html>
  );
}
