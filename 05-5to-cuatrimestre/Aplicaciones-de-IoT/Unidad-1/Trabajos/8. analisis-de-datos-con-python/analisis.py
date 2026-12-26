"""Temperatura y humedad por minuto a partir de datos.csv."""
import matplotlib.pyplot as plt
import matplotlib.dates as mdates
import pandas as pd

# La fecha viene como día/mes/año y sin segundos.
df = pd.read_csv("datos.csv")
df["fecha"] = pd.to_datetime(df["fecha"], format="%d/%m/%Y %H:%M")

# Varias lecturas comparten el mismo minuto: se resumen para no encimarlas.
minuto = df.groupby("fecha")[["temperatura", "humedad"]].agg(["min", "mean", "max"])
print(minuto.round(1))

fig, ejes = plt.subplots(2, figsize=(10, 7), sharex=True)
series = [("temperatura", "Temperatura (°C)", (30, 37)), ("humedad", "Humedad (%)", (0, 100))]

for eje, (columna, titulo, limites) in zip(ejes, series):
    datos = minuto[columna]
    eje.fill_between(datos.index, datos["min"], datos["max"], color="#2a78d6", alpha=0.18, linewidth=0)
    eje.plot(datos.index, datos["mean"], color="#2a78d6", linewidth=2, marker="o", markersize=6)
    eje.set_title(titulo, loc="left", fontsize=12)
    eje.set_ylim(limites)
    eje.grid(axis="y", color="#e1e0d9")
    eje.set_axisbelow(True)
    for lado in ("top", "right", "left"):
        eje.spines[lado].set_visible(False)
    eje.tick_params(length=0)

ejes[0].annotate("promedio del minuto", (datos.index[2], minuto["temperatura"]["mean"].iloc[2]),
                 xytext=(0, 24), textcoords="offset points", ha="center", color="#52514e",
                 arrowprops={"arrowstyle": "-", "color": "#898781"})
ejes[0].annotate("mínimo y máximo", (datos.index[4], minuto["temperatura"]["min"].iloc[4]),
                 xytext=(0, -22), textcoords="offset points", ha="center", color="#52514e",
                 arrowprops={"arrowstyle": "-", "color": "#898781"})
ejes[1].xaxis.set_major_formatter(mdates.DateFormatter("%H:%M"))
ejes[1].xaxis.set_major_locator(mdates.MinuteLocator(interval=1))

fig.tight_layout()
fig.savefig("temperatura-y-humedad.png", dpi=110)
