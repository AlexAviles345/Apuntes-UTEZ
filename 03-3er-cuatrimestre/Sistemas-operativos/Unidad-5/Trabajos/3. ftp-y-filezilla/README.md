# FTP y FileZilla

Investigación y prácticas individuales: qué es FTP, subir un archivo a un servidor en la nube y revisar el hardware de un equipo desde la terminal.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Explicar FTP y FileZilla | Cumple parcialmente, un dato es impreciso |
| Subir un archivo a un servidor EC2 | Cumple |
| Consultar procesador, memoria, dispositivos y discos | Cumple |

## Investigación

**FTP** es un protocolo para transferir archivos entre equipos de una red.

- Funciona en cualquier sistema operativo.
- Permite subir y bajar archivos.
- Tiene clientes gráficos, así que no hace falta saber comandos.

**FileZilla** es uno de esos clientes. Se conecta a un servidor para subir, descargar o modificar archivos.

## Transferencia

1. Conectar FileZilla al servidor EC2 con la clave privada.
2. Subir `Integradora.txt` a la carpeta `~/Semana_14`.
3. Comprobar desde la terminal del servidor:

```bash
ls Semana_14
cat Semana_14/Integradora.txt
```

El contenido coincide con el archivo local.

## Hardware

```bash
lscpu
cat /proc/cpuinfo
free -m
lspci -k
lsusb
lsmod
fdisk -cul
```

| Partición | Tipo |
|---|---|
| `sda1` | Linux, con marca de arranque |
| `sda2` | Extendida |
| `sda5` | Lógica, para intercambio |

El disco mide 21.5 GB. `sda5` es la primera lógica: esa numeración siempre empieza en 5.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las prácticas están completas. La investigación presenta a FTP como un protocolo cifrado, y la transferencia no usó FTP.
**Comprobado con:** lectura de la investigación, las capturas de la práctica y la documentación de los protocolos.

### Lo que está bien

- Explica la diferencia entre el protocolo y el programa que lo usa.
- Comprueba el archivo desde el servidor, no solo en FileZilla.

### Errores y cómo corregirlos

> **Dice que FTP «soporta conexiones encriptadas con certificados SSL».**
> **Por qué está mal:** FTP envía todo como texto, incluida la contraseña. El que cifra con certificados es **FTPS**, una extensión que se configura aparte.
> **Cómo mejorarlo:** «FTP no cifra. FTPS le agrega certificados TLS, y SFTP usa SSH».

> **No menciona que la práctica usó SFTP.**
> **Por qué está mal:** la conexión al EC2 se hizo por SSH, en el puerto 22. Es otro protocolo, y es la razón por la que no hizo falta instalar un servidor FTP.
> **Cómo mejorarlo:** agregar SFTP a la investigación y compararlo con FTP.

### Mejoras opcionales

- Usar `free -h`, que elige la unidad más clara.
- Usar `lsblk` para ver los discos. Es más fácil de leer que `fdisk` y no requiere permisos de administrador.
- No indica las fuentes que se consultaron.

## Conceptos para repasar

- [Transferir archivos](../../Guia%20de%20estudio%20-%20Teoria.md#10-transferir-archivos)
- [Revisar el hardware](../../Guia%20de%20estudio%20-%20Teoria.md#11-revisar-el-hardware)

[Volver a los trabajos](../README.md)
