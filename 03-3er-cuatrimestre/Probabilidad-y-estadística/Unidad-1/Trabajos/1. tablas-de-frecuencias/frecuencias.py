"""Tabla de distribución de frecuencias y medidas de un conjunto de datos.

Uso:
    python frecuencias.py            muestra la tabla y las medidas
    python frecuencias.py --grafica  también guarda el histograma (necesita matplotlib)
"""
import math
import statistics as st
import sys

DATOS = [
    695, 922, 1183, 2259, 3167, 3305, 4397, 4688, 4715, 4721, 5667,
    6745, 6821, 7342, 7499, 7597, 7780, 7940, 8918, 9808, 9925,
]


def tabla_de_frecuencias(datos):
    """Devuelve el ancho de clase y una lista de clases con sus frecuencias."""
    n = len(datos)
    k = round(1 + 3.322 * math.log10(n))  # regla de Sturges
    menor, mayor = min(datos), max(datos)
    ancho = (mayor - menor) / k

    clases = []
    acumulada = 0
    for i in range(k):
        inferior = menor + i * ancho
        superior = inferior + ancho
        ultima = i == k - 1
        # Cada clase incluye su límite inferior. La última incluye también el superior.
        fi = sum(inferior <= x < superior or (ultima and x == mayor) for x in datos)
        acumulada += fi
        clases.append({
            "inferior": inferior,
            "superior": superior,
            "marca": (inferior + superior) / 2,
            "fi": fi,
            "Fi": acumulada,
            "fr": fi / n,
        })
    return ancho, clases


def medidas_agrupadas(ancho, clases):
    """Media, mediana, moda y desviaciones calculadas solo con la tabla."""
    n = clases[-1]["Fi"]
    media = sum(c["marca"] * c["fi"] for c in clases) / n

    m = next(i for i, c in enumerate(clases) if c["Fi"] >= n / 2)
    anterior = clases[m - 1]["Fi"] if m > 0 else 0
    mediana = clases[m]["inferior"] + (n / 2 - anterior) / clases[m]["fi"] * ancho

    # Si dos clases empatan en frecuencia, usa la primera.
    j = max(range(len(clases)), key=lambda i: clases[i]["fi"])
    antes = clases[j - 1]["fi"] if j > 0 else 0
    despues = clases[j + 1]["fi"] if j < len(clases) - 1 else 0
    d1, d2 = clases[j]["fi"] - antes, clases[j]["fi"] - despues
    moda = clases[j]["inferior"] + d1 / (d1 + d2) * ancho

    suma = sum(c["fi"] * (c["marca"] - media) ** 2 for c in clases)
    return media, mediana, moda, math.sqrt(suma / n), math.sqrt(suma / (n - 1))


def guardar_histograma(clases, ancho, ruta="histograma.png"):
    import matplotlib
    matplotlib.use("Agg")
    import matplotlib.pyplot as plt

    fig, ax = plt.subplots(figsize=(8, 4.2))
    barras = ax.bar([c["inferior"] for c in clases], [c["fi"] for c in clases],
                    width=ancho, align="edge", color="#257de0", edgecolor="white", linewidth=2)
    ax.bar_label(barras, padding=3)
    limites = [c["inferior"] for c in clases] + [clases[-1]["superior"]]
    ax.set_xticks(limites, [f"{x:.0f}" for x in limites])
    ax.set(xlabel="Límites de clase", ylabel="Frecuencia absoluta")
    ax.spines[["top", "right"]].set_visible(False)
    fig.savefig(ruta, dpi=140, bbox_inches="tight")
    print(f"\nHistograma guardado en {ruta}")


if __name__ == "__main__":
    ancho, clases = tabla_de_frecuencias(DATOS)
    print(f"n = {len(DATOS)}, k = {len(clases)}, ancho = {ancho:.0f}\n")
    print("Clase           Marca   fi  Fi     fr     fp")
    for c in clases:
        cierre = "]" if c is clases[-1] else ")"
        clase = f"[{c['inferior']:.0f}, {c['superior']:.0f}{cierre}"
        print(f"{clase:<14}{c['marca']:>7.0f}{c['fi']:>5}{c['Fi']:>4}{c['fr']:>7.4f}{c['fr']:>7.2%}")

    media, mediana, moda, poblacional, muestral = medidas_agrupadas(ancho, clases)
    modas = st.multimode(DATOS)
    texto_moda = "no hay" if len(modas) == len(DATOS) else ", ".join(map(str, modas))
    print("\n                        Sin agrupar   Agrupados")
    print(f"Media                   {st.mean(DATOS):>11.2f}{media:>12.2f}")
    print(f"Mediana                 {st.median(DATOS):>11.2f}{mediana:>12.2f}")
    print(f"Moda                    {texto_moda:>11}{moda:>12.2f}")
    print(f"Desviación poblacional  {st.pstdev(DATOS):>11.2f}{poblacional:>12.2f}")
    print(f"Desviación muestral     {st.stdev(DATOS):>11.2f}{muestral:>12.2f}")

    if "--grafica" in sys.argv:
        guardar_histograma(clases, ancho)
