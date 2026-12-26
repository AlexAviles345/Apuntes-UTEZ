# Manual de MongoDB

Cómo instalar MongoDB en Windows, conectarse y traer una base que está en la nube.

## Objetivo

| Requisito | Estado |
|---|---|
| Instalar el servidor, la terminal y las herramientas | Cumple |
| Iniciar un servidor local | Cumple |
| Copiar una base de Atlas al equipo | Cumple parcialmente |
| Restaurar un respaldo | Cumple parcialmente |

## Qué se instala

| Programa | Para qué sirve | Descarga |
|---|---|---|
| **MongoDB Community Server** | Guarda los datos. Incluye `mongod` | [Servidor](https://www.mongodb.com/try/download/community) |
| **mongosh** | Terminal para escribir consultas | [Terminal](https://www.mongodb.com/try/download/shell) |
| **Database Tools** | Respaldar, restaurar, importar y exportar | [Herramientas](https://www.mongodb.com/try/download/database-tools) |

```mermaid
flowchart LR
    S["mongosh"] -->|consultas| M["mongod<br/>puerto 27017"]
    T["mongodump<br/>mongorestore"] -->|respaldos| M
    M --> D[("Carpeta de datos")]
```

## 1. Instalar el servidor

1. Elige la versión actual, tu sistema y el paquete `msi`.

   <img src="imagenes/descarga-de-mongodb.webp" alt="Opciones de descarga: versión, plataforma Windows x64 y paquete msi" width="420">

2. Abre el instalador y acepta la licencia.
3. Elige **Complete**. **Custom** permite cambiar la carpeta.

   <img src="imagenes/tipo-de-instalacion.webp" alt="Instalador de MongoDB con las opciones Complete y Custom" width="420">

4. Deja marcada la opción de instalar como servicio. Así MongoDB inicia junto con Windows.
5. *MongoDB Compass* es una interfaz gráfica opcional.

## 2. Instalar la terminal y las herramientas

Las dos se descargan como `zip` y no necesitan instalador:

1. Descomprime cada archivo.
2. Abre una terminal en su carpeta `bin`, o agrega esa carpeta a la variable `PATH` para usarlas desde cualquier lugar.

## 3. Conectarse

Si MongoDB está instalado como servicio, ya está encendido:

```bash
mongosh
```

```text
Connecting to: mongodb://127.0.0.1:27017/
test>
```

Para usar otra carpeta de datos, se inicia a mano. La carpeta debe existir y el puerto debe estar libre:

```bash
mongod --dbpath "ruta/de/tus/datos" --port 27018
mongosh --port 27018
```

La primera terminal se queda abierta mientras se use el servidor.

También se puede usar un programa como DataGrip. En un servidor local sin usuarios, `User` y `Password` van vacíos:

<img src="imagenes/conexion-desde-datagrip.webp" alt="Conexión a localhost en el puerto 27017 desde DataGrip" width="480">

## 4. Copiar una base desde Atlas

1. En Atlas, abre **Network Access** y permite la dirección desde la que te conectas.
2. En **Connect > Drivers**, copia la cadena de conexión.
3. Haz el respaldo. Sin la contraseña en el comando, la herramienta la pide:

   ```bash
   mongodump --uri="mongodb+srv://USUARIO@SERVIDOR.mongodb.net/sample_training" --out=respaldo
   ```

4. Restáuralo en tu equipo:

   ```bash
   mongorestore respaldo
   ```

5. Revisa el resultado con `show dbs` en `mongosh`.

## 5. Restaurar un respaldo en un solo archivo

```bash
mongorestore --drop --archive=consultora.bson
```

`--drop` borra cada colección antes de restaurarla. Úsalo solo si no te importa perder lo que ya tenía.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La instalación está completa y en orden. Dos comandos tienen errores y falta hablar de seguridad.
**Comprobado con:** `mongodump`, `mongorestore`, `mongoexport` y `mongoimport` en MongoDB 8.0.17 local. No se repitió la instalación ni la copia desde Atlas.

### Lo que está bien

- Explica en qué carpeta se ejecuta cada comando.
- Avisa que una ruta con espacios va entre comillas.
- Deja que la herramienta pida la contraseña en lugar de escribirla.

### Errores y cómo corregirlos

> **Una opción no existe.**
> **Por qué está mal:** escribe `mongod --path`. El servidor no inicia.
> **Cómo mejorarlo:** `mongod --dbpath`.

> **Los guiones no son los correctos.**
> **Por qué está mal:** el procesador de texto cambió `--out` y `--archive` por una raya larga. Al copiarlos, la terminal no los reconoce.
> **Cómo mejorarlo:** escribir los comandos en bloques de código.

> **Recomienda borrar la carpeta de datos si el servidor no inicia.**
> **Por qué está mal:** ahí están todas las bases. Se pierden sin aviso.
> **Cómo mejorarlo:** leer primero el mensaje de error. Lo más común es que el puerto esté ocupado por el servicio, y basta con usar otro con `--port`.

> **Llama archivo `.bson` a la carpeta del respaldo.**
> **Por qué está mal:** `--out` crea una carpeta. Con la extensión parece un archivo.
> **Cómo mejorarlo:** `--out=respaldo`. Para un solo archivo se usa `--archive`.

### Mejoras opcionales

- El servidor local no tiene usuarios. Si se va a conectar otra persona hay que activar la autenticación.
- No permitir todas las direcciones en Atlas (`0.0.0.0/0`), salvo para una prueba corta.

## Conceptos para repasar

- [Respaldar y restaurar](../../Guia%20de%20estudio%20-%20Teoria.md#7-respaldar-y-restaurar)

[Volver a los trabajos](../README.md)
