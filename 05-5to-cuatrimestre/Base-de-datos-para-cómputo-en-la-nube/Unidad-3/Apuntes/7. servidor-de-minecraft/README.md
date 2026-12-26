# Servidor de Minecraft

Un servidor de Minecraft Java que se instala solo al crear la instancia. Muestra para qué sirven los **datos de usuario** de EC2.

## Crear el servidor

1. Lanza una instancia con estas opciones:

   | Opción | Valor |
   |---|---|
   | Sistema | Amazon Linux 2023 |
   | Tipo | `t3.large`, con 8 GB de memoria. **No es gratuito** |
   | Puertos | 22 desde tu IP y 25565 desde las direcciones de quienes van a jugar |
   | Disco | 10 GB |

2. Abre [servidor-minecraft.sh](servidor-minecraft.sh) y escribe la dirección de descarga en `URL_SERVIDOR`. Se copia de la [página oficial](https://www.minecraft.net/es-es/download/server).
3. Lee el [contrato de uso](https://www.minecraft.net/es-es/eula). Si estás de acuerdo, cambia `ACEPTO_EULA` a `true`.
4. Pega el guion en **Detalles avanzados > Datos de usuario** y lanza la instancia.
5. Espera unos minutos y conéctate desde Minecraft con la dirección pública.

El juego y el servidor deben tener la misma versión. Cada versión también pide una versión mínima de Java, que se cambia en `JAVA`.

## Qué hace el guion

1. Instala Java.
2. Crea un usuario sin permisos de administración.
3. Descarga el servidor.
4. Lo registra como servicio. Así inicia con la máquina y se vuelve a encender si falla.

```bash
sudo systemctl status minecraft      # ver si está encendido
sudo journalctl -u minecraft -f      # ver qué está pasando
sudo systemctl stop minecraft        # apagarlo y guardar el mundo
```

Se revisó la sintaxis del guion. No se ejecutó en AWS.

## Qué observar

- El guion de clase iniciaba el juego directamente, como `root`. Al reiniciar la máquina ya no encendía, y un problema en el juego afectaba a todo el servidor.
- Los datos de usuario se ejecutan **una vez**, al crear la instancia.
- El mundo está en el disco de la instancia. Si se elimina, se pierde: haz una copia de `/opt/minecraft/world`.

[Teoría: EC2](../../Guia%20de%20estudio%20-%20Teoria.md#4-ec2-servidores-virtuales) · [Volver a los apuntes](../README.md)
