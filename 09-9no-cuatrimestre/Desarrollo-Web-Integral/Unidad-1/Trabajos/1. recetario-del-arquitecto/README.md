# El recetario del arquitecto

Infografía con una ficha por cada servicio de AWS que se usa para publicar una aplicación web: qué problema resuelve, cuándo usarlo, cuándo no y qué alternativa hay.

## Objetivo

| Requisito | Dónde | Estado |
|---|---|---|
| Presentar ocho servicios de AWS | [Infografía](recetario-del-arquitecto.webp) | Cumple |
| Dar problema, uso, límite, ejemplo, costo y alternativa de cada uno | Siete de las ocho fichas | Cumple parcialmente |
| Explicar Lambda | Última ficha | No cumple |

No se conserva el enunciado. Los requisitos se dedujeron de los campos que se repiten en cada ficha.

## La infografía

![Infografía con ocho fichas: EC2, RDS, S3, balanceador de carga, Auto Scaling, CloudFront, DynamoDB y Lambda](recetario-del-arquitecto.webp)

Se recortó el encabezado con los datos del alumno.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Siete fichas orientan bien, pero la de Lambda describe otro servicio.
**Comprobado con:** la documentación actual de cada servicio.

### Lo que está bien

- Todas las fichas usan los mismos seis campos, así que se comparan de un vistazo.
- "NO usar" obliga a pensar en el límite, que es lo que más se olvida.
- Los colores agrupan: naranja para cómputo, azul para bases de datos y verde para almacenamiento.

### Errores y cómo corregirlos

> **La ficha de Lambda repite la de DynamoDB.**
> **Por qué está mal:** dice "Base NoSQL rápida", "Relaciones SQL complejas" y "MongoDB". Lambda no guarda datos: ejecuta código cuando algo lo llama.
> **Cómo mejorarlo:** cambiar la ficha por esta:
>
> | Campo | Texto corregido |
> |---|---|
> | Problema | Ejecutar código sin administrar servidores |
> | Usar | Tareas cortas: una API pequeña, procesar una imagen |
> | NO usar | Procesos de más de 15 minutos o carga alta y constante |
> | Ejemplo | Guardar los datos de un formulario de contacto |
> | Costo | Bajo: se paga por llamada y por duración |
> | Alternativa | Azure Functions o un contenedor en Fargate |

> **"Problema" describe el servicio, no el problema.**
> **Por qué está mal:** "Servidores virtuales en la nube" dice qué es EC2, no qué necesidad resuelve. Con esa frase nadie sabe si es lo que busca.
> **Cómo mejorarlo:** escribir la necesidad: "necesito un servidor completo y control del sistema operativo".

> **Las alternativas no son del mismo tipo.**
> **Por qué está mal:** unas comparan con otro proveedor (Azure VM, Google Cloud Storage) y otras con otra forma de hacerlo en AWS (MySQL en EC2).
> **Cómo mejorarlo:** separar en dos campos, "Otra opción en AWS" y "Equivalente en otra nube".

> **"Costo: Medio" no ayuda a decidir.**
> **Por qué está mal:** cinco fichas dicen lo mismo, y el costo depende del uso.
> **Cómo mejorarlo:** decir qué se paga. Por ejemplo, S3 cobra por GB guardado, peticiones y descarga; Lambda, por llamadas y duración.

### Mejoras opcionales

- Agregar un dato que cambia la decisión: EC2 y RDS cobran aunque nadie los use; Lambda y DynamoDB bajo demanda, no.
- Aclarar que "NO usar: Apps locales" en CloudFront se refiere a usuarios que están todos en la misma ciudad que el servidor.

## Tabla corregida

| Servicio | Necesidad que resuelve | Se paga por | Otra opción en AWS |
|---|---|---|---|
| EC2 | Un servidor completo | Hora encendida | Fargate, Lambda |
| RDS | Base relacional con respaldos incluidos | Hora encendida y GB | Aurora |
| S3 | Guardar archivos sin límite | GB, peticiones y descarga | EFS |
| Balanceador | Repartir visitas entre servidores | Hora y tráfico | API Gateway |
| Auto Scaling | Agregar o quitar servidores solo | Nada: se pagan los servidores | Lambda, que ya escala sola |
| CloudFront | Entregar archivos cerca del usuario | GB y peticiones | Descarga directa de S3 |
| DynamoDB | Lecturas por clave muy rápidas | Lecturas, escrituras y GB | DocumentDB |
| Lambda | Ejecutar código al ocurrir algo | Llamadas y duración | Fargate |

## Conceptos para repasar

- [Costos en la nube](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#14-de-qué-se-compone-el-costo)
- [Publicar en AWS](../../../Unidad-4/Guia%20de%20estudio%20-%20Teoria.md)

[Volver a los trabajos](../README.md)
