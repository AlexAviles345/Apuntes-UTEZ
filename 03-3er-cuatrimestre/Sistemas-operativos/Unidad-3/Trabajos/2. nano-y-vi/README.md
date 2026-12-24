# Editores nano y vi

Dos prácticas individuales. Primero se prueba cada editor con un archivo de texto, y después se usa para agrandar la letra de la consola.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Crear y editar archivos con nano y con vi | Cumple |
| Cambiar el tamaño de letra de la consola | Cumple |
| Mostrar el antes y el después | Cumple |

## Pasos

```bash
sudo nano /etc/default/console-setup     # primera práctica
sudo vi /etc/default/console-setup       # segunda práctica
```

Se cambia una línea del archivo:

```text
FONTSIZE="16x32"
```

```bash
sudo update-grub
reboot
```

| | |
|---|---|
| Guardar y salir en **nano** | <kbd>Ctrl</kbd>+<kbd>S</kbd> y <kbd>Ctrl</kbd>+<kbd>X</kbd> |
| Guardar y salir en **vi** | <kbd>Esc</kbd> y `:wq` |

**Antes**

![Consola con letra pequeña](capturas/fuente-antes.webp)

**Después**

![La misma consola con letra grande y el historial de comandos](capturas/fuente-despues.webp)

## Revisión del trabajo

**Resultado:** Cumple. La letra cambia con los dos editores.
**Comprobado con:** las capturas de la práctica y los manuales de `console-setup` y `setupcon`.

### Lo que está bien

- Repite la misma tarea con ambos editores, así se nota la diferencia.
- Usa `sudo` solo para el archivo del sistema.
- Comprueba el cambio con capturas comparables.

### Mejoras opcionales

- Quitar `sudo update-grub`. Regenera el menú de arranque y no tiene relación con la letra. El cambio se aplica por el reinicio.
- Aplicar el cambio sin reiniciar:

  ```bash
  sudo setupcon
  ```

- Copiar el archivo antes de editarlo: `sudo cp /etc/default/console-setup{,.bak}`.
- Evitar `rm *` para limpiar. En esta práctica solo quedaron las carpetas, y todos los archivos se borraron sin preguntar. Es mejor escribir los nombres: `rm prueba.txt prueba_alexandro.txt`.

## Conceptos para repasar

- [Editor nano](../../Guia%20de%20estudio%20-%20Teoria.md#9-editor-nano)
- [Editor vi](../../Guia%20de%20estudio%20-%20Teoria.md#10-editor-vi)

[Volver a los trabajos](../README.md)
