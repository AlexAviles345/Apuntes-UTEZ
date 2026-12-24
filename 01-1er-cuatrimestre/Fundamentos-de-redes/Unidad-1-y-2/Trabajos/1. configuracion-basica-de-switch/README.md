# Configuración básica de un switch

Primera configuración de un switch Cisco en Packet Tracer: nombre, contraseñas, aviso de acceso y prueba de conexión entre dos computadoras. Práctica realizada en equipo.

## Objetivo

| Requisito | Cómo se resuelve | Estado |
|---|---|---|
| Conectar dos computadoras a un switch | Una interfaz por computadora | Cumple |
| Cambiar el nombre del switch | `hostname` | Cumple |
| Proteger consola, modo privilegiado y acceso remoto | `password`, `login` y `enable secret` | Cumple |
| Ocultar las contraseñas en la configuración | `service password-encryption` | Cumple |
| Mostrar un aviso al entrar | `banner motd` | Cumple |
| Comprobar la conexión | `ping` entre las computadoras | Cumple |

## Topología

```mermaid
flowchart LR
    PC1["PC1<br/>192.168.1.1"] --- S1["Switch S1"]
    S1 --- PC2["PC2<br/>192.168.1.2"]
```

Ambas computadoras usan la máscara `255.255.255.0`.

![Dos computadoras conectadas a un switch en Packet Tracer](imagenes/01-topologia.webp)

El cable celeste es el de consola. Conecta PC0 con el switch para configurarlo, y no transporta el tráfico entre las computadoras.

## Archivo de Packet Tracer

[configuracion-basica-de-switch.pkt](configuracion-basica-de-switch.pkt), creado con la versión 8.2.1.

| Acceso | Contraseña de ejemplo |
|---|---|
| Consola y líneas remotas | `cisco` |
| Modo privilegiado | `class` |

Son contraseñas de práctica muy conocidas. No deben usarse en un equipo real.

En el archivo, las computadoras se llaman PC0 y PC1 y usan `192.1.0.1` y `192.1.0.2`. El diagrama y el procedimiento ya tienen las direcciones corregidas.

## Procedimiento

1. Asigna el nombre y protege el modo privilegiado.

   ```text
   Switch> enable
   Switch# configure terminal
   Switch(config)# hostname S1
   S1(config)# enable secret <contraseña>
   ```

2. Protege la consola y las líneas remotas.

   ```text
   S1(config)# line console 0
   S1(config-line)# password <contraseña>
   S1(config-line)# login
   S1(config-line)# exit
   S1(config)# line vty 0 15
   S1(config-line)# password <contraseña>
   S1(config-line)# login
   S1(config-line)# exit
   ```

3. Oculta las contraseñas y agrega el aviso.

   ```text
   S1(config)# service password-encryption
   S1(config)# banner motd #Solo acceso al personal de Soporte y Sistemas#
   S1(config)# end
   ```

4. Guarda los cambios.

   ```text
   S1# copy running-config startup-config
   ```

5. Asigna las direcciones a las computadoras y prueba la conexión.

   ```text
   C:\> ping 192.168.1.2
   ```

Con las direcciones del archivo, el resultado es:

```text
C:\> ping 192.1.0.2
Reply from 192.1.0.2: bytes=32 time<1ms TTL=128

Packets: Sent = 4, Received = 4, Lost = 0 (0% loss)
```

`show running-config` permite comparar las contraseñas antes y después de cifrarlas.

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** revisión de los comandos y de la configuración que contiene el archivo. La simulación no se repitió.

### Lo que está bien

- Cada cambio se comprobó antes de continuar.
- Se usó `enable secret`, que guarda un hash.

### Errores y cómo corregirlos

> **Las direcciones elegidas no eran privadas.** Computadoras de la red `192.1.0.0`.
> **Por qué está mal:** ese rango es público. En la simulación funciona, pero en una red conectada a Internet impediría llegar a los equipos que sí lo tienen asignado.
> **Cómo mejorarlo:** usar un rango privado, como `192.168.1.0/24`. Es el que aparece en este procedimiento.

> **La configuración no está guardada en el switch.** Archivo de Packet Tracer.
> **Por qué está mal:** solo está en la memoria de trabajo. Si el switch se reinicia, pierde el nombre, las contraseñas y el aviso.
> **Cómo mejorarlo:** ejecutar `copy running-config startup-config`, como en el paso 4.

### Mejoras opcionales

> **El acceso remoto queda disponible por Telnet.** Líneas `vty`.
> **Por qué conviene cambiarlo:** Telnet envía las contraseñas sin cifrar.
> **Cómo mejorarlo:** habilitar SSH con un usuario local. El switch también necesita una dirección IP en su VLAN de administración.
>
> ```text
> S1(config)# ip domain-name ejemplo.local
> S1(config)# username admin secret <contraseña>
> S1(config)# crypto key generate rsa
> S1(config)# ip ssh version 2
> S1(config)# line vty 0 15
> S1(config-line)# login local
> S1(config-line)# transport input ssh
> ```
>
> Al generar la llave, elige al menos 2048 bits.

## Conceptos para repasar

- [Modos de Cisco IOS](../../Guia%20de%20estudio%20-%20Teoria.md#4-modos-de-cisco-ios)
- [Configuración inicial](../../Guia%20de%20estudio%20-%20Teoria.md#5-configuración-inicial)

[Volver a los trabajos](../README.md)
