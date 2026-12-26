# API Gateway

Dar una dirección HTTPS a una API publicada en Elastic Beanstalk, que solo usa HTTP.

## 1. Crear la API

1. En **API Gateway**, elige **Crear una API** y el tipo **API HTTP**.
2. Escribe un nombre. Deja vacías las rutas y la etapa `$default`.
3. Revisa y crea.

## 2. Crear una ruta

En **Develop > Routes**, presiona **Crear** y elige el método y la ruta:

<img src="imagenes/crear-ruta.webp" alt="Crear la ruta GET /api/especies" width="560">

No tiene que llamarse igual que en la API original, pero así es más fácil de seguir.

## 3. Conectarla

1. En **Develop > Integrations**, elige la ruta y presiona **Crear y asociar una integración**.
2. En el tipo, elige **URI del HTTP**:

   <img src="imagenes/integracion-http.webp" alt="Tipos de integración con la opción URI del HTTP seleccionada" width="440">

3. Escribe el método y la dirección **completa** de la API original, con su ruta.

## 4. Probar

En la sección de la API aparece su dirección. Agrégale la ruta:

```text
https://IDENTIFICADOR.execute-api.REGION.amazonaws.com/api/especies
```

## Rutas con parámetro

El nombre va entre llaves en los dos lados:

| | Valor |
|---|---|
| Ruta | `GET /api/especies/{id}` |
| Integración | `http://DIRECCION_DE_LA_API/api/especies/{id}` |

## Una ruta para todo

Con muchas rutas es más rápido crear una sola que reenvíe cualquier método y dirección:

| | Valor |
|---|---|
| Ruta | `ANY /{proxy+}` |
| Integración | `http://DIRECCION_DE_LA_API/{proxy}` |

También se puede exportar la configuración desde **Develop > Export**, editar el archivo y volver a cargarlo.

## Qué cuidar

- **CORS se configura en un solo lugar.** Si se activa en API Gateway, su configuración reemplaza la que envía la API.
- **La dirección original sigue abierta.** API Gateway cifra el camino hasta AWS, pero no revisa quién hace la petición. La API debe seguir pidiendo el token.
- Entre API Gateway y Elastic Beanstalk se usa HTTP. En un proyecto real, el entorno lleva su propio certificado.

[Teoría: API Gateway](../../Guia%20de%20estudio%20-%20Teoria.md#9-api-gateway-y-https) · [Volver a los apuntes](../README.md)
