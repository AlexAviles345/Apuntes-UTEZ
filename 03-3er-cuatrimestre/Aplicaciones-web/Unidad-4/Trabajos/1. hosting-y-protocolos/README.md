# Hosting y protocolos de transferencia

Investigación individual sobre los tipos de hosting y los protocolos con los que se suben archivos a un servidor.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Qué es el hosting y qué tipos hay | Cumple |
| Proveedores | Cumple |
| Protocolos FTP, SFTP y SSH | Cumple parcialmente |
| Herramientas para transferir archivos | Cumple parcialmente |

## Hosting

El hosting es el servicio que guarda un sitio en un servidor conectado a internet, para que cualquiera pueda abrirlo.

| Tipo | Idea principal | Límite |
|---|---|---|
| Compartido | Varios sitios en un servidor. Es barato y sencillo | Si un sitio consume mucho, afecta a los demás |
| VPS | Recursos propios dentro de un servidor compartido | Hay que saber administrarlo |
| Dedicado | Un servidor para un solo cliente | Costo alto |
| En la nube | Usa varios servidores y crece según la demanda | El costo es menos predecible |
| Administrado | El proveedor se encarga del mantenimiento | Menos control |

**Proveedores revisados:** Wix, Bluehost, HostGator, GoDaddy, SiteGround y Hostinger. Wix es distinto a los demás: es un creador de sitios que incluye el hosting, y no permite subir una aplicación propia. Los precios y planes cambian, así que conviene consultarlos en cada sitio.

## Protocolos

| Protocolo | Para qué sirve | Puerto | ¿Cifra? |
|---|---|---|---|
| FTP | Transferir archivos | 21 | No |
| SFTP | Transferir archivos dentro de SSH | 22 | Sí |
| SSH | Abrir una terminal en el servidor | 22 | Sí |

```mermaid
flowchart LR
    C[Tu computadora] -->|"FTP: contraseña visible"| S1[Servidor]
    C -->|"SSH: terminal"| S2[Servidor]
    C -->|"SFTP: archivos, dentro de SSH"| S2
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Los tipos de hosting están bien explicados. En los protocolos hay una comparación incorrecta y las herramientas no corresponden al tema.
**Comprobado con:** lectura del contenido y comparación con la documentación de los protocolos.

### Lo que está bien

- Explica para quién conviene cada tipo de hosting, no solo su definición.
- Distingue FTP de SFTP e indica que el segundo cifra la información.

### Errores y cómo corregirlos

> **Dice que SSH es más seguro que SFTP.**
> **Por qué está mal:** SFTP funciona **dentro** de SSH y tiene la misma protección. Lo que cambia es la tarea: uno abre una terminal y el otro transfiere archivos.
> **Cómo mejorarlo:** comparar FTP, que no cifra, con SFTP y SSH, que sí lo hacen.

> **Las herramientas no son clientes de estos protocolos.**
> **Por qué está mal:** menciona Filestage, FileCloud y WeTransfer, que sirven para compartir o revisar archivos entre personas. No son lo que se usa para subir un sitio a un servidor.
> **Cómo mejorarlo:** FileZilla y WinSCP con ventanas, o `sftp`, `scp` y `rsync` en la terminal.

> **No explica el riesgo de FTP.**
> **Por qué está mal:** FTP envía el usuario y la contraseña sin cifrar. Es la razón principal para no usarlo y el trabajo no lo dice.
> **Cómo mejorarlo:** agregarlo junto con la alternativa, SFTP.

### Mejoras opcionales

- Agregar FTPS, que es FTP cifrado con TLS y se confunde con SFTP.
- Indicar los puertos, necesarios para configurar el firewall.
- El título «Tipos de hosting» se repite sobre la lista de proveedores.

## Fuentes consultadas

[Qué es un hosting](https://es.wix.com/blog/que-es-un-hosting) · [Tipos de hosting](https://es.wix.com/blog/tipos-de-hosting) · [Comparación de proveedores](https://es.wix.com/blog/mejores-hostings) · [Hosting web](https://www.hostinger.mx/tutoriales/que-es-un-hosting) · [FTP, SFTP y SSH](https://www.cdmon.com/es/blog/protocolos-de-transferencia-de-archivos-ftp-sftp-y-ssh) · [SSH](https://www.arsys.es/blog/ssh) · [FTP](https://www.arsys.es/soporte/hosting-web/ftp/que-es-ftp)

## Conceptos para repasar

- [Tipos de hosting](../../Guia%20de%20estudio%20-%20Teoria.md#2-tipos-de-hosting)
- [Protocolos para transferir archivos](../../Guia%20de%20estudio%20-%20Teoria.md#4-protocolos-para-transferir-archivos)

[Volver a la materia](../../../README.md)
