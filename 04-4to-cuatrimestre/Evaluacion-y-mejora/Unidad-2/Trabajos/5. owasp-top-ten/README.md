# OWASP Top Ten

Resumen de los diez riesgos de seguridad más graves de las aplicaciones web, según la edición 2021 de OWASP.

## Objetivo

Objetivo inferido del contenido.

| Requisito | Estado |
|---|---|
| Describir los diez riesgos | Cumple |
| Explicar cómo prevenir cada uno | Cumple parcialmente: en inyección falta la medida principal |
| Dar un ejemplo de ataque | Cumple |

## Contenido

| Riesgo | Cómo se previene | Ejemplo |
|---|---|---|
| **A01 Pérdida de control de acceso** | Denegar por defecto, limitar CORS y deshabilitar el listado de carpetas | Alguien cambia la dirección a una página de administración y entra sin permiso |
| **A02 Fallas criptográficas** | No guardar datos innecesarios; cifrarlos guardados y en tránsito, con algoritmos vigentes | La base descifra las tarjetas al leerlas, así que una inyección SQL las obtiene en texto claro |
| **A03 Inyección** | Validar en el servidor, escapar caracteres especiales y usar `LIMIT` | Un `id` manipulado cambia la consulta |
| **A04 Diseño inseguro** | Usar patrones seguros, verificar en cada capa y separar las capas | Un cine permite reservar cientos de asientos sin pagar |
| **A05 Configuración incorrecta** | Quitar funciones que no se usan, separar componentes y enviar encabezados de seguridad | El servidor muestra la lista de archivos y se descargan las clases de Java |
| **A06 Componentes vulnerables** | Quitar dependencias sin uso, llevar un inventario de versiones y descargar de fuentes oficiales | Una falla de Struts 2 (CVE-2017-5638) permitía ejecutar código en el servidor |
| **A07 Fallas de autenticación** | Doble factor, sin contraseñas por defecto y con límite de intentos | Se prueban listas de contraseñas filtradas de otros sitios |
| **A08 Fallas de integridad** | Firmas digitales, dependencias confiables y revisión de cambios | Un equipo instala una actualización sin firmar |
| **A09 Fallas de registro y monitoreo** | Registrar accesos fallidos con contexto y tener un plan de respuesta | Un proveedor de nube tardó en avisar a una aerolínea que se habían filtrado más de diez años de datos de pasajeros |
| **A10 SSRF** | Validar las direcciones, bloquear por defecto en el firewall y deshabilitar redirecciones | El servidor recibe `file:///etc/passwd` y devuelve el archivo |

### Un ejemplo de inyección

El código une el parámetro a la consulta:

```java
String query = "SELECT * FROM accounts WHERE custID='" + request.getParameter("id") + "'";
```

Con `' UNION SELECT SLEEP(10);--` la consulta cambia y la base tarda diez segundos en responder. Así se confirma que es vulnerable.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** comparación con [OWASP Top 10:2021](https://owasp.org/Top10/2021/) y [OWASP Top 10:2025](https://owasp.org/Top10/2025/).

### Lo que está bien

- Cubre los diez riesgos con prevención y un ejemplo en cada uno.
- Los ejemplos son concretos y están bien relacionados con el riesgo.

### Errores y cómo corregirlos

> **Falta la defensa principal contra la inyección.**
>
> **Por qué está mal:** validar y escapar ayuda, pero es fácil olvidar un caso. OWASP recomienda primero separar los datos de la consulta. `LIMIT` solo reduce cuántos registros se filtran.
>
> **Cómo mejorarlo:** usar consultas parametrizadas:
>
> ```java
> PreparedStatement query = connection.prepareStatement("SELECT * FROM accounts WHERE custID = ?");
> query.setString(1, request.getParameter("id"));
> ```

> **La lista ya cambió.**
>
> **Por qué está mal:** no era un error cuando se hizo, pero en 2025 OWASP publicó otra edición. Cambió el orden, SSRF pasó a formar parte de A01 y entraron dos riesgos: la cadena de suministro de software y el mal manejo de condiciones excepcionales.
>
> **Cómo mejorarlo:** revisar la [comparación de las dos ediciones](../../Guia%20de%20estudio%20-%20Teoria.md#11-pruebas-de-seguridad-y-owasp).

### Mejoras opcionales

- Buscar cada riesgo en un proyecto propio. En los trabajos de [Aplicaciones web orientadas a servicios](../../../../Aplicaciones-web-orientadas-a-servicios/README.md) hay ejemplos de control de acceso y configuración.
- Practicar en [OWASP Juice Shop](https://owasp.org/www-project-juice-shop/), una tienda insegura a propósito.

## Conceptos para repasar

- [Pruebas de seguridad y OWASP](../../Guia%20de%20estudio%20-%20Teoria.md#11-pruebas-de-seguridad-y-owasp)
- [Inyección SQL](../../Guia%20de%20estudio%20-%20Teoria.md#inyección-sql)

[Volver a los trabajos](../README.md)
