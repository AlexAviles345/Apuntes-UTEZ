# Usuarios y permisos

Práctica individual: crear y eliminar usuarios, y cambiar permisos con letras y con números.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Crear usuarios, dos con UID específico | Cumple |
| Eliminar dos usuarios | Cumple |
| Dejar al grupo solo con lectura, usando letras | Cumple |
| Dueño todo, grupo escritura y ejecución, otros lectura, usando números | Cumple |

## Usuarios

```bash
sudo useradd Halcones3a
sudo useradd DSM3aUTEZ
sudo useradd -u 1020 cafeteria
sudo useradd -u 1240 rectoria
cat /etc/passwd

sudo userdel Halcones3a
sudo userdel rectoria
cat /etc/passwd
```

Al final quedan dos:

```text
DSM3aUTEZ:x:1003:1003::/home/DSM3aUTEZ:/bin/sh
cafeteria:x:1020:1020::/home/cafeteria:/bin/sh
```

## Permisos

```bash
touch filepermiso1.sh
chmod g-wrx filepermiso1.sh     # quita todo al grupo
chmod g+r filepermiso1.sh       # le da lectura
ls -l

touch filepermiso2.sh
chmod 734 filepermiso2.sh
```

| Archivo | Resultado | Dueño | Grupo | Otros |
|---|---|---|---|---|
| `filepermiso1.sh` | `-rw-r--r--` | Lee y escribe | Lee | Lee |
| `filepermiso2.sh` | `-rwx-wxr--` | 7: todo | 3: escribe y ejecuta | 4: lee |

## Revisión del trabajo

**Resultado:** Cumple. Los usuarios y los permisos quedan como se pide.
**Comprobado con:** ejecución de los comandos en Ubuntu 24.04. Los usuarios se crearon en un entorno aislado.

### Lo que está bien

- Calcula bien `734`: 4+2+1, 2+1 y 4.
- Practica las dos formas de `chmod`.
- Comprueba los usuarios en `/etc/passwd`.

### Mejoras opcionales

- Agregar `-m` y una contraseña. Estos usuarios todavía no pueden entrar: `/etc/passwd` anuncia `/home/cafeteria`, pero la carpeta no existe.

  ```bash
  sudo useradd -m -s /bin/bash cafeteria
  sudo passwd cafeteria
  ```

- Unir los dos `chmod` en uno: `chmod g=r filepermiso1.sh`.
- Mostrar `ls -l filepermiso2.sh`. La práctica no enseña el resultado de `chmod 734`.
- Usar `userdel -r` para borrar también la carpeta, si existe.

## Conceptos para repasar

- [Administrar usuarios](../../Guia%20de%20estudio%20-%20Teoria.md#3-administrar-usuarios)
- [Permisos de archivos](../../Guia%20de%20estudio%20-%20Teoria.md#5-permisos-de-archivos)

[Volver a los trabajos](../README.md)
