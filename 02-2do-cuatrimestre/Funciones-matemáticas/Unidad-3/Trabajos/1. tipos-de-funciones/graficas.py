"""Dibuja los nueve tipos de funciones y marca sus puntos y asíntotas.

Uso:
    pip install numpy matplotlib
    python graficas.py

Guarda dos imágenes en la carpeta actual: algebraicas.png y trascendentes.png.
"""
import matplotlib
matplotlib.use("Agg")
import matplotlib.pyplot as plt
import numpy as np

AZUL, NARANJA, GRIS = "#257de0", "#f47230", "#777777"

# título, función, tramos donde existe, límites (x0, x1, y0, y1),
# puntos importantes y asíntotas ("x" o "y", valor)
ALGEBRAICAS = [
    ("Constante\n$f(x) = 4$", lambda x: np.full_like(x, 4.0),
     [(-6, 6)], (-6, 6, -1, 7), [(0, 4)], []),
    ("Lineal\n$f(x) = \\frac{1}{2}x + 3$", lambda x: x / 2 + 3,
     [(-8, 4)], (-8, 4, -2, 6), [(-6, 0), (0, 3)], []),
    ("Cuadrática\n$f(x) = 3x^2 - 5x + 5$", lambda x: 3 * x**2 - 5 * x + 5,
     [(-2, 4)], (-2, 4, -1, 14), [(5 / 6, 35 / 12), (0, 5)], []),
    ("Cúbica\n$f(x) = x^3 - 7x^2 + 12x - 7$", lambda x: x**3 - 7 * x**2 + 12 * x - 7,
     [(-1, 6)], (-1, 6, -12, 8), [(1.1315, -0.9354), (3.5352, -7.8794), (4.8063, 0)], []),
    ("Irracional\n$f(x) = \\sqrt{x + 4}$", lambda x: np.sqrt(x + 4),
     [(-4, 8)], (-6, 8, -1, 5), [(-4, 0), (0, 2)], []),
    ("Racional\n$f(x) = \\frac{x + 3}{x - 2}$", lambda x: (x + 3) / (x - 2),
     [(-8, 1.99), (2.01, 12)], (-8, 12, -8, 10), [(-3, 0), (0, -1.5)], [("x", 2), ("y", 1)]),
]
TRASCENDENTES = [
    ("Exponencial\n$f(x) = 6^x$", lambda x: 6.0**x,
     [(-3, 2)], (-3, 2, -1, 10), [(0, 1), (1, 6)], [("y", 0)]),
    ("Logarítmica\n$f(x) = \\log_{10}(3x + 2)$", lambda x: np.log10(3 * x + 2),
     [(-2 / 3 + 1e-6, 8)], (-2, 8, -2, 2), [(-1 / 3, 0), (0, np.log10(2))], [("x", -2 / 3)]),
    ("Trigonométrica\n$f(x) = \\cos(2x + 9)$", lambda x: np.cos(2 * x + 9),
     [(-6, 3)], (-6, 3, -2, 2), [(-4.5, 1), (-4.5 + np.pi, 1)], []),
]


def dibujar(funciones, filas, columnas, archivo):
    fig, ejes = plt.subplots(filas, columnas, figsize=(4.4 * columnas, 3.9 * filas))
    for ax, (titulo, f, tramos, limites, puntos, asintotas) in zip(ejes.ravel(), funciones):
        x0, x1, y0, y1 = limites
        ax.axhline(0, color="#aaaaaa", linewidth=1.2)
        ax.axvline(0, color="#aaaaaa", linewidth=1.2)
        for eje, valor in asintotas:
            linea = ax.axvline if eje == "x" else ax.axhline
            linea(valor, color=NARANJA, linewidth=1.8, linestyle="--")
        for inicio, fin in tramos:
            x = np.linspace(inicio, fin, 800)
            ax.plot(x, f(x), color=AZUL, linewidth=2.2)
        for px, py in puntos:
            ax.plot(px, py, "o", color=AZUL, markersize=7)
        ax.set(xlim=(x0, x1), ylim=(y0, y1))
        ax.set_title(titulo, fontsize=13, pad=10)
        ax.grid(color="#ececec")
        ax.set_axisbelow(True)
        ax.tick_params(length=0, labelsize=10, labelcolor=GRIS)
        ax.spines[:].set_visible(False)
    fig.tight_layout(h_pad=2)
    fig.savefig(archivo, dpi=110)
    plt.close(fig)
    print("Guardada:", archivo)


if __name__ == "__main__":
    dibujar(ALGEBRAICAS, 2, 3, "algebraicas.png")
    dibujar(TRASCENDENTES, 1, 3, "trascendentes.png")
