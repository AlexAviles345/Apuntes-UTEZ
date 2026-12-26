# %% CELDA 1

import pandas as pd
import datetime
import matplotlib.pyplot as plt
from matplotlib.ticker import (AutoMinorLocator, MultipleLocator)
from dateutil.parser import parse
import seaborn as sns

# %% CELDA 2

f = "Tb_DHT111.csv"
df = pd.read_csv(f, usecols=[0,1,2,3], header=None, parse_dates={"tiempo":[3]}, skiprows=1,index_col="tiempo")
df = df.rename(columns={0:"id"})
df = df.rename(columns={1:"temp"})
df = df.rename(columns={2:"hum"})
del(df["id"])
df

# %% CELDA 3

fig, ax = plt.subplots(figsize=(15,8))
fig.suptitle("GRAFICA TEMPERATURA")

fecha1 = parse("2024-01-30 21:32")
fecha2 = fecha1 + pd.Timedelta("7 MIN")
ax.set_xlim(fecha1,fecha2)
ax.xaxis.set_minor_locator(AutoMinorLocator(6))
colors = df.temp.to_list()

ax.set_ylim(20,50)
ax.set_yticks(range(20,51,1))
ax.set_ylabel("Temp [C]")
ax.set_xlabel("Tiempo [MM-DD HH]")

ax.scatter(df.index,df.temp,c=colors,cmap="jet",s=15)
#ax.scatter(df.index,df.hum,c=colors,cmap="Reds",s=15)
ax.plot(df.index,df.temp, linestyle="--")
#ax.plot(df.index,df.hum, linestyle="--")
plt.gcf().autofmt_xdate()


ax.grid()
ax.grid(which='minor', color='#CCCCCC', linestyle=':')

fig.savefig("TEMPERATURA.png")

# %% CELDA 4

fig, ax = plt.subplots(figsize=(15,8))
fig.suptitle("GRAFICA HUMEDAD")

fecha1 = parse("2024-01-30 21:32")
fecha2 = fecha1 + pd.Timedelta("7 MIN")
ax.set_xlim(fecha1,fecha2)
ax.xaxis.set_minor_locator(AutoMinorLocator(6))
colors = df.hum.to_list()

ax.set_ylim(0,100)
ax.set_yticks(range(0,101,10))
ax.set_ylabel("Humedad [%]")
ax.set_xlabel("Tiempo [MM-DD HH]")

ax.scatter(df.index, df.hum,c=colors,cmap="jet",s=15)
ax.plot(df.index,df.hum, linestyle="--")
plt.gcf().autofmt_xdate()

fig.savefig("Prueba_plot.png")

ax.grid()
ax.grid(which='minor', color='#CCCCCC', linestyle=':')

fig.savefig("HUMEDAD.png")


# %% CELDA 5

fig, ax = plt.subplots(2, figsize=(15,12))
fig.suptitle("DATA FRAME")

fecha1 = parse("2024-01-30 21:32")
fecha2 = fecha1 + pd.Timedelta("7 MIN")

ax[0].set_xlim(fecha1,fecha2)
ax[0].xaxis.set_minor_locator(AutoMinorLocator(6))


ax[1].set_xlim(fecha1,fecha2)
ax[1].xaxis.set_minor_locator(AutoMinorLocator(6))



colors1 = df.temp.to_list()
colors2 = df.hum.to_list()

ax[0].set_ylim(20,50)
ax[0].set_yticks(range(20,51,1))
ax[0].set_ylabel("Temp [C]")
ax[0].set_xlabel("Tiempo [MM-DD HH]")

ax[0].scatter(df.index,df.temp,c=colors,cmap="jet",s=15, linestyle="-")
ax[0].plot(df.index,df.temp, linestyle="--")


ax[0].legend(title="GRAFICA TEMPERATURA")


ax[0].grid()
ax[0].grid(which='minor', color='#CCCCCC', linestyle=':')

ax[1].set_ylim(0,100)
ax[1].set_yticks(range(0,101,5))
ax[1].set_ylabel("Humedad [%]")
ax[1].set_xlabel("Tiempo [MM-DD HH]")

ax[1].scatter(df.index,df.hum,c=colors,cmap="jet",s=15)
ax[1].plot(df.index,df.hum, linestyle="--")


ax[1].legend(title="GRAFICA HUMEDAD")

ax[1].grid()
ax[1].grid(which='minor', color='#CCCCCC', linestyle=':')

plt.gcf().autofmt_xdate()

fig.savefig("TEMP_HUM.png")
