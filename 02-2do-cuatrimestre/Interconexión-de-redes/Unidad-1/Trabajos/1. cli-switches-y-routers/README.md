# CLI de switches y routers

Resumen de los comandos básicos para proteger e identificar un switch o un router Cisco.

## Objetivo

Conocer la secuencia de comandos que deja un equipo nuevo con nombre, contraseñas y aviso de acceso.

| Requisito | Estado |
|---|---|
| Proteger la consola, el modo privilegiado y el acceso remoto | Cumple |
| Asignar nombre y mensaje de aviso | Cumple |
| Ocultar las contraseñas en la configuración | Cumple |
| Revisar el resultado | Cumple |

## Comandos

| Paso | Comandos | Para qué sirve |
|---|---|---|
| Entrar a configurar | `enable`, `configure terminal` | Pasar al modo de configuración global |
| Proteger la consola | `line console 0`, `password <contraseña>`, `login` | Pedir contraseña al conectarse con el cable |
| Proteger el modo privilegiado | `enable secret <contraseña>` | Guardar la contraseña como hash |
| Proteger el acceso remoto | `line vty 0 15`, `password <contraseña>`, `login` | Pedir contraseña en Telnet o SSH |
| Poner nombre | `hostname S1` | Identificar el equipo |
| Avisar | `banner motd #Mensaje#` | Mostrar un texto antes de iniciar sesión |
| Ocultar contraseñas | `service password-encryption` | Que no se lean en `show running-config` |
| Revisar | `show running-config` | Ver la configuración activa |

La misma secuencia, lista para escribirse en un switch:

```text
Switch> enable
Switch# configure terminal
Switch(config)# hostname S1
S1(config)# enable secret <contraseña>
S1(config)# line console 0
S1(config-line)# password <contraseña>
S1(config-line)# login
S1(config-line)# exit
S1(config)# line vty 0 15
S1(config-line)# password <contraseña>
S1(config-line)# login
S1(config-line)# exit
S1(config)# service password-encryption
S1(config)# banner motd #Solo personal autorizado#
S1(config)# end
S1# show running-config
```

En un router suelen bastar las líneas `vty 0 4`. Los switches tienen 16, de la 0 a la 15.

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** comparación de cada comando con las configuraciones guardadas en las prácticas de esta materia.

### Lo que está bien

- Cubre los tres accesos: consola, remoto y modo privilegiado.
- Usa `enable secret`, que es más seguro que `enable password`.

### Errores y cómo corregirlos

> **Falta guardar la configuración.** Al final de la secuencia.
> **Por qué está mal:** los cambios quedan solo en la RAM. Si el equipo se reinicia, se pierden todos.
> **Cómo mejorarlo:** terminar siempre con `copy running-config startup-config`.

> **No se indica cómo salir de cada modo.** Entre la consola, las líneas VTY y la configuración global.
> **Por qué está mal:** quien sigue la lista paso a paso puede escribir un comando en el modo equivocado y obtener un error.
> **Cómo mejorarlo:** agregar `exit` para subir un nivel o `end` para volver al modo privilegiado, como en el bloque anterior.

### Mejoras opcionales

- `service password-encryption` solo oculta el texto; el cifrado de tipo 7 se revierte con facilidad.
- Para administrar el equipo a distancia conviene usar [SSH](../../Guia%20de%20estudio%20-%20Teoria.md#5-acceso-remoto-con-ssh) en lugar de Telnet.

## Conceptos para repasar

- [Modos de IOS](../../Guia%20de%20estudio%20-%20Teoria.md#1-modos-de-ios)
- [Contraseñas](../../Guia%20de%20estudio%20-%20Teoria.md#3-contraseñas)

[Volver a los trabajos](../README.md)
