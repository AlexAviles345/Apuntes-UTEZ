# Ayuda, comodines y filtros

Tres prácticas guiadas individuales: habilidades de línea de comandos, obtener ayuda, y tuberías con búsqueda de texto.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Comodines, comillas y operadores | Cumple |
| Consultar manuales y localizar archivos | Cumple |
| Redirigir la salida y los errores | Cumple |
| Filtrar con tuberías, `find` y `grep` | Cumple |

## Primera parte: línea de comandos

```bash
whoami
uname -n
echo $PATH
which date
echo D*
echo [!DP]*

echo Today is $(date)                    # muestra la fecha
echo This is the command '`date`'        # muestra el texto `date`
echo "D*"                                # muestra D*, sin buscar archivos

echo Hello; echo Linux; echo Student     # ejecuta los tres
echo Success && false && echo Bye        # se detiene en false
false || echo Fail Or                    # muestra Fail Or
true || echo Nothing to see here         # no muestra nada
history 5
```

| Patrón | Significado |
|---|---|
| `D*` | Empieza con D |
| `D*n*s` | Empieza con D, contiene n y termina en s |
| `??????` | Seis caracteres |
| `D????????` | D y ocho caracteres más |
| `?????*s` | Seis o más caracteres, y termina en s |
| `[DP]*` / `[!DP]*` | Empieza / no empieza con D o P |
| `[D-P]*` / `[!D-P]*` | Empieza / no empieza con una letra entre D y P |

## Segunda parte: ayuda

```bash
man date
man -k password             # busca una palabra. Igual que apropos
man -f passwd               # descripción de una línea. Igual que whatis
man 5 passwd                # el archivo, no el comando
info date
date --help
ls /usr/share/doc
locate crontab
locate -b "\crontab"        # solo el nombre exacto
whereis passwd
```

## Tercera parte: tuberías y búsquedas

```bash
echo Greetings > mymessage                      # reemplaza
echo "How are you?" >> mymessage                # agrega
find /etc -name hosts 2> err.txt                # solo los errores
find /etc -name hosts > std.out 2> std.err      # cada uno en su archivo
find /etc -name hosts >find.out 2>&1            # ambos juntos
tr a-z A-Z < myfile

cut -d: -f1 /etc/passwd | sort | more
ls /etc | tail -5
head -n -20 /etc/passwd

find ~ -name "*bash*"
find ~/Music -mmin -5
find /usr -size +2M
find /usr/share/bug -type d -ls

cd /etc
grep '^root' passwd
grep 'sync$' passwd
grep 'sshd|root|operator' passwd                # no encuentra nada
grep -E 'sshd|root|operator' passwd             # sí encuentra
egrep 'no(b|n)' passwd
grep -E '[0-9]{3}' passwd
```

## Revisión del trabajo

**Resultado:** Cumple. Completa las tres prácticas y resuelve los errores que aparecen.
**Comprobado con:** ejecución de los comodines, las redirecciones, los filtros y `grep` en Ubuntu 24.04.

### Lo que está bien

- Compara la misma orden con comillas simples, dobles e invertidas, y se ve la diferencia.
- Separa la salida normal de los errores en archivos distintos.
- Prueba `grep` sin `-E` y con `-E`, lo que explica para qué sirve la opción.

### Mejoras opcionales

- Usar `grep -E` en lugar de `egrep`, que está en desuso.
- Preferir `$(comando)` a las comillas invertidas. La práctica usa las dos formas.
- Escribir los conjuntos de `tr` entre comillas: `tr 'a-z' 'A-Z'`.
- Dos comandos fallaron y conviene saber por qué:
  - `wich date`: el nombre correcto es `which`.
  - `!94`: el historial de esa sesión no llegaba a ese número.

## Conceptos para repasar

- [Comodines](../../Guia%20de%20estudio%20-%20Teoria.md#6-comodines)
- [Comillas y sustitución](../../Guia%20de%20estudio%20-%20Teoria.md#7-comillas-y-sustitución)
- [Redirecciones](../../Guia%20de%20estudio%20-%20Teoria.md#12-redirecciones)
- [Buscar texto con grep](../../Guia%20de%20estudio%20-%20Teoria.md#14-buscar-texto-con-grep)

[Volver a los trabajos](../README.md)
