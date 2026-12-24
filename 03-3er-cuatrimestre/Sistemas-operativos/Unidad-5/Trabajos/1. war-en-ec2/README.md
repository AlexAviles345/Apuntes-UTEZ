# WAR en EC2

Práctica individual: publicar en un servidor de Amazon la aplicación web del [proyecto integrador](../../../../Integradora-I/Proyecto-integrador/README.md).

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Servidor EC2 con Tomcat funcionando | Cumple |
| Subir el WAR desde el administrador | Cumple |
| Abrir la aplicación desde Internet | Cumple |

## Pasos

1. Generar el archivo `Gestion_Citas_war.war` desde IntelliJ IDEA.
2. Entrar al administrador de Tomcat 10.1.
3. En **Archivo WAR a desplegar**, seleccionar el archivo y pulsar **Desplegar**.
4. Comprobar que aparece en la lista con `true` en **Ejecutándose**.
5. Abrir `/Gestion_Citas_war/`.

![Lista de aplicaciones de Tomcat con Gestion_Citas_war en ejecución](capturas/aplicaciones-en-tomcat.webp)

![Formulario de inicio de sesión de la aplicación publicada](capturas/inicio-de-sesion.webp)

## Revisión del trabajo

**Resultado:** Cumple. La aplicación queda publicada y muestra su inicio de sesión.
**Comprobado con:** las capturas de la práctica. El servidor ya no existe.

### Lo que está bien

- Usa Tomcat 10.1, la versión que corresponde a los paquetes `jakarta` del proyecto.
- Comprueba el estado en el administrador y también en el navegador.

### Errores y cómo corregirlos

> **El inicio de sesión funciona por HTTP.**
> **Por qué está mal:** el usuario y la contraseña viajan sin cifrar. Cualquiera en la misma red puede leerlos. El navegador lo advierte con «No es seguro».
> **Cómo mejorarlo:** activar HTTPS con un certificado de Let's Encrypt, por ejemplo con Nginx delante de Tomcat.

> **El administrador de Tomcat se abre con la IP pública.**
> **Por qué está mal:** quien adivine la contraseña puede subir su propio WAR y ejecutar código en el servidor.
> **Cómo mejorarlo:** conservar la restricción original y entrar con un túnel SSH.
>
> ```bash
> ssh -i mi-clave.pem -L 8080:localhost:8080 ubuntu@<ip-del-servidor>
> ```

### Mejoras opcionales

- Nombrar el archivo `citas.war` para tener una dirección más corta, o `ROOT.war` para usar la raíz.
- Quitar `examples`, `docs` y `host-manager`, que no se usan.
- Automatizar la copia del WAR con `scp`.

## Conceptos para repasar

- [Administrador de Tomcat](../../Guia%20de%20estudio%20-%20Teoria.md#6-administrador-de-tomcat)
- [Desplegar un WAR](../../Guia%20de%20estudio%20-%20Teoria.md#9-desplegar-un-war)
- [Antes de publicar](../../Guia%20de%20estudio%20-%20Teoria.md#12-antes-de-publicar)

[Volver a los trabajos](../README.md)
