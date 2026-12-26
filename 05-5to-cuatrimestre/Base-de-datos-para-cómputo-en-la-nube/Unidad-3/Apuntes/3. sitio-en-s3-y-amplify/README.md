# Sitio en S3 y Amplify

Publicar una página de React hecha con Vite, primero en Amplify y después en S3.

## 1. Preparar los archivos

```bash
npm create vite@latest mi-sitio -- --template react
cd mi-sitio
npm install
npm run build
```

El resultado queda en `dist`. Es lo único que se publica.

## 2. Publicar en Amplify

1. Comprime el **contenido** de `dist`, no la carpeta. `index.html` debe quedar en el primer nivel del `.zip`.
2. En **AWS Amplify**, elige **Implementar una aplicación** y **Desplegar sin Git**.
3. Arrastra el `.zip` y presiona **Guardar e implementar**.
4. Abre el dominio que aparece:

   <img src="imagenes/sitio-publicado.webp" alt="Página de inicio de Vite y React publicada" width="460">

## 3. Publicar en S3

1. Crea un bucket de uso general. El nombre debe ser único en todo AWS.
2. Desactiva el bloqueo de acceso público y confirma:

   <img src="imagenes/bloqueo-de-acceso-publico.webp" alt="Opciones de bloqueo de acceso público desactivadas" width="640">

3. Sube el contenido de `dist`, incluida la carpeta `assets`.
4. En **Permisos > Política de bucket**, permite la lectura. La política está en la [teoría](../../Guia%20de%20estudio%20-%20Teoria.md#7-publicar-la-página-s3-y-amplify).
5. En **Propiedades > Alojamiento de sitios web estáticos**, actívalo y escribe los dos documentos:

   <img src="imagenes/alojamiento-de-sitio-estatico.webp" alt="Alojamiento de sitios estáticos activado con sus documentos de índice y error" width="640">

6. Abre la dirección que aparece al final de **Propiedades**.

Si la aplicación usa rutas de React, escribe `index.html` también en *Documento de error*.

> **Dos formas de permitir la lectura.** En clase se usaron ACL, que son permisos por archivo. AWS recomienda dejarlas desactivadas y usar la política del bucket, que es una sola regla para todos.

## 4. Eliminar

- **Amplify:** en **Configuración de la aplicación > Configuración general**, elige **Eliminar aplicación**.
- **S3:** primero **Vaciar** el bucket y después **Eliminar**.

## Qué observar

- La dirección de S3 usa HTTP. Amplify ya incluye HTTPS.
- Un bucket público es solo para la página. No guardes respaldos ni documentos ahí.
- Las variables de Vite (`VITE_…`) quedan escritas en los archivos al compilar. Cualquiera puede leerlas: no son para contraseñas.

[Teoría: S3 y Amplify](../../Guia%20de%20estudio%20-%20Teoria.md#7-publicar-la-página-s3-y-amplify) · [Volver a los apuntes](../README.md)
