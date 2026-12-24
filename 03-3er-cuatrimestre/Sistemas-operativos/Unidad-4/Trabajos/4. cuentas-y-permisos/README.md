# Cuentas, dueños y permisos

Tres prácticas guiadas individuales: consultar cuentas, administrarlas y controlar el acceso a los archivos.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Consultar usuarios, grupos y sesiones | Cumple |
| Crear un grupo y un usuario, y eliminarlo | Cumple |
| Cambiar permisos de archivos y carpetas | Cumple |
| Cambiar dueño y grupo | Cumple |

## Primera parte: consultar cuentas

```bash
grep sysadmin /etc/passwd
getent passwd sysadmin
man 5 passwd
id
groups
who
w
head -3 /etc/shadow          # sin permiso
sudo head -3 /etc/shadow     # con permiso
```

## Segunda parte: administrar cuentas

Como `root`:

```bash
groupadd -r research                                   # grupo de sistema
usermod -aG research sysadmin                          # agrega sin quitar los demás
id sysadmin
useradd -G research -c 'Linux Student' -m student      # con carpeta personal
getent passwd student
passwd student
last student                                           # sus inicios de sesión
userdel -r student                                     # elimina con su carpeta
```

## Tercera parte: permisos y dueños

```bash
cd /tmp
mkdir priv-dir pub-dir
touch priv-dir/priv-file pub-dir/pub-file

chmod o-rx priv-dir                  # otros no entran
chmod o+w pub-dir                    # otros pueden crear archivos
chmod g-rw,o-r priv-dir/priv-file    # solo el dueño
chmod a=rw pub-dir/pub-file          # todos leen y escriben

echo "date" > test.sh
./test.sh                            # permiso denegado
chmod u+x test.sh
./test.sh                            # muestra la fecha
stat test.sh
chmod 775 test.sh
```

Como `root`:

```bash
chown root:root pub-dir
chown bin pub-dir/pub-file
chgrp -R users priv-dir
```

```text
drwxrwx--- 2 sysadmin users … priv-dir
-rw------- 1 sysadmin users … priv-dir/priv-file
```

## Revisión del trabajo

**Resultado:** Cumple. Completa las tres prácticas.
**Comprobado con:** ejecución en Ubuntu 24.04 de los permisos y de la creación de cuentas, en un entorno aislado. `chown` y `chgrp` se revisaron con la salida de la práctica.

### Lo que está bien

- Usa `usermod -aG`. Sin `-a` habría quitado a `sysadmin` de sus otros grupos.
- Crea el usuario con `-m` y lo elimina con `-r`, así no deja carpetas.
- Muestra que `/etc/shadow` solo se lee con permisos de administrador.
- Prueba el script antes y después de `chmod u+x`.

### Mejoras opcionales

- Agregar `#!/bin/bash` a `test.sh`. Funciona sin él, pero deja a cada shell decidir cómo ejecutarlo.
- Evitar `o+w` en una carpeta compartida. Cualquiera puede borrar archivos ajenos. Con `chmod 1777` cada quien borra solo los suyos.
- Usar `775` solo si el grupo debe modificar el script. Para lo demás basta `755`.

## Conceptos para repasar

- [Usuarios y grupos](../../Guia%20de%20estudio%20-%20Teoria.md#1-usuarios-y-grupos)
- [Privilegios con sudo](../../Guia%20de%20estudio%20-%20Teoria.md#4-privilegios-con-sudo)
- [Permisos especiales](../../Guia%20de%20estudio%20-%20Teoria.md#6-permisos-especiales)

[Volver a los trabajos](../README.md)
