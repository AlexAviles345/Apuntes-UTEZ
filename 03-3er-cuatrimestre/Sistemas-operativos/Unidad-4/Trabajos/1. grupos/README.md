# Gestión de grupos

Práctica individual: crear grupos con número automático y con número elegido, y eliminar dos.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Crear tres grupos | Cumple |
| Crear tres grupos con GID específico | Cumple |
| Eliminar dos grupos | Cumple |
| Comprobar cada cambio | Cumple |

## Comandos

```bash
sudo groupadd Halcones3a
sudo groupadd DSM3aUTEZ
sudo groupadd SistemasOp
cat /etc/group

sudo groupadd -g 1020 Docencia1
sudo groupadd -g 1240 Cecadec
sudo groupadd -g 1024 Docencia4
cat /etc/group

sudo groupdel Halcones3a
sudo groupdel Cecadec
cat /etc/group
```

| Grupo | GID | Al final |
|---|---|---|
| `Halcones3a` | 1002, automático | Eliminado |
| `DSM3aUTEZ` | 1003, automático | Existe |
| `SistemasOp` | 1004, automático | Existe |
| `Docencia1` | 1020 | Existe |
| `Cecadec` | 1240 | Eliminado |
| `Docencia4` | 1024 | Existe |

## Revisión del trabajo

**Resultado:** Cumple. La lista final contiene solo los cuatro grupos esperados.
**Comprobado con:** ejecución de los comandos en Ubuntu 24.04, dentro de un entorno aislado.

### Lo que está bien

- Revisa `/etc/group` después de cada etapa.
- Usa `-g` solo cuando se pide un número específico.

### Mejoras opcionales

- Ver solo lo necesario: `getent group Docencia1` o `tail -6 /etc/group`.
- Mostrar en la evidencia los dos `groupdel`. Solo se ve la lista final.
- Usar minúsculas en los nombres. Es la costumbre en Linux y evita errores, porque distingue mayúsculas.

## Conceptos para repasar

- [Usuarios y grupos](../../Guia%20de%20estudio%20-%20Teoria.md#1-usuarios-y-grupos)
- [Administrar grupos](../../Guia%20de%20estudio%20-%20Teoria.md#2-administrar-grupos)

[Volver a los trabajos](../README.md)
