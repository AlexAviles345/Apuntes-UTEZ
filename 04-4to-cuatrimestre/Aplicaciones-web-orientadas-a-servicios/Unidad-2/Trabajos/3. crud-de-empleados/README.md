# API y cliente web de empleados

API para administrar empleados, departamentos, cuentas bancarias y mascotas, con una página web que consume la parte de empleados.

## Objetivo

Objetivo inferido del código, la página y la colección de peticiones.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Representar relaciones de uno a uno, uno a muchos y muchos a muchos | [Employee.java](api/src/main/java/utez/edu/mx/myApi/ejercicio1/employee/Employee.java#L25), líneas 25 a 39 | Cumple |
| CRUD de empleados | [EmployeeService.java](api/src/main/java/utez/edu/mx/myApi/ejercicio1/employee/EmployeeService.java) | Cumple parcialmente |
| CRUD de departamentos y mascotas | [department](api/src/main/java/utez/edu/mx/myApi/ejercicio1/department) y [pet](api/src/main/java/utez/edu/mx/myApi/pet) | Cumple |
| CRUD de cuentas bancarias | [BillService.java](api/src/main/java/utez/edu/mx/myApi/ejercicio1/bill/BillService.java) | No cumple |
| Consultar, registrar, editar y eliminar desde una página | [main.js](cliente/src/js/main.js) | Cumple parcialmente |

## Cómo funciona

```mermaid
erDiagram
    DEPARTMENT ||--o{ EMPLOYEE : tiene
    EMPLOYEE ||--o| BILL : recibe_pago_en
    EMPLOYEE }o--o{ ROL : desempena
    TYPE ||--o{ PET : clasifica
    EMPLOYEE {
        bigint id PK
        varchar full_name
        varchar e_mail
        bigint id_department FK
    }
    BILL {
        bigint id PK
        varchar account_number
        varchar card_number
        varchar nip
        bigint id_employee FK
    }
```

La relación de muchos a muchos entre empleados y roles se guarda en una tabla intermedia, `employee_has_roles`. JPA la crea y la llena a partir de `@JoinTable`.

| Ruta base | Qué administra |
|---|---|
| `/api/employee` | Empleados |
| `/api/department` | Departamentos |
| `/api/bill` | Cuentas; `/api/bill/employee/{id}` busca la de un empleado |
| `/api/pet` | Mascotas |

### La página

![Tabla de empleados con botones para editar y eliminar](imagenes/01-lista-de-empleados.webp)

Al cargar, pide la lista a la API con `fetch` y construye una fila por empleado. El mismo formulario sirve para enviar el registro nuevo:

![Ventana para registrar un empleado con nombre, correo y departamento](imagenes/02-nuevo-registro.webp)

```mermaid
sequenceDiagram
    participant P as Página
    participant A as API
    participant B as MySQL
    P->>A: POST /api/employee
    A->>B: INSERT
    B-->>A: id nuevo
    A-->>P: 200 y mensaje
    P->>A: GET /api/employee
    A-->>P: Lista actualizada
```

La página y la API usan puertos distintos, así que son orígenes distintos. `@CrossOrigin(origins = "*")` permite que el navegador entregue la respuesta.

## Ejecución

Necesitas Java 17, [Maven](https://maven.apache.org/download.cgi) y MySQL.

1. Ejecuta las dos primeras instrucciones de [datos.sql](datos.sql) para crear la base.

2. Entra a la carpeta `api`, copia [.env.example](api/.env.example) con el nombre `.env` y escribe tus datos.

   | Variable | Qué debe tener |
   |---|---|
   | `DB_URL` | Dirección de la base, como `jdbc:mysql://localhost:3306/api` |
   | `DB_USER` | Tu usuario de MySQL |
   | `DB_PASSWORD` | La contraseña de ese usuario |

3. Inicia la aplicación en el puerto 8081. Las tablas se crean solas.

   ```bash
   mvn spring-boot:run
   ```

4. Ejecuta el resto de [datos.sql](datos.sql) para agregar los datos de prueba.

5. Abre [index.html](cliente/index.html) en el navegador, o importa la [colección de Postman](empleados.postman_collection.json).

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La página permite consultar, registrar, editar y eliminar empleados. Las cuentas bancarias no pueden registrarse y eliminar una borra también al empleado.
**Comprobado con:** la API con MySQL y la página en el navegador. Se probaron las relaciones, las eliminaciones y los datos incompletos.

### Lo que está bien

- Representa los cuatro tipos de relación de JPA.
- `@JsonIgnore` evita ciclos al convertir a JSON.
- La página actualiza la tabla después de cada operación, sin recargar.
- Al eliminar, primero pide confirmación.

### Errores y cómo corregirlos

> **No se pueden registrar cuentas, y eliminar una borra al empleado.** [Bill.java](api/src/main/java/utez/edu/mx/myApi/ejercicio1/bill/Bill.java#L23), líneas 23 y 24.
> **Por qué está mal:** `cascade = CascadeType.ALL` aplica al empleado todo lo que se hace con la cuenta. Al guardar, intenta crear un empleado que ya existe y responde 500. Al eliminar, lo borra. La cascada debe ir del dueño hacia lo que le pertenece: si se elimina al empleado, se elimina su cuenta.
> **Cómo mejorarlo:** en `Bill`, quitar la cascada:
>
> ```java
> @OneToOne
> @JoinColumn(name = "id_employee", referencedColumnName = "id", unique = true, nullable = false)
> private Employee employee;
> ```
>
> En [Employee.java](api/src/main/java/utez/edu/mx/myApi/ejercicio1/employee/Employee.java#L29), línea 29, dejar solo la eliminación:
>
> ```java
> @OneToOne(mappedBy = "employee", cascade = CascadeType.REMOVE)
> ```

> **Consultar la cuenta de un empleado puede devolver la de otro.** [BillService.java](api/src/main/java/utez/edu/mx/myApi/ejercicio1/bill/BillService.java#L34), línea 34.
> **Por qué está mal:** usa `findById`, que busca por el id de la cuenta, no del empleado. En la prueba, la empleada 3 aparece sin cuenta y al empleado 2 le corresponde la de ella.
> **Cómo mejorarlo:** usar la consulta que ya existe en el repositorio: `billRepository.findByEmployeeId(id)`.

> **No se puede eliminar a un empleado con cuenta o roles.** [EmployeeRepository.java](api/src/main/java/utez/edu/mx/myApi/ejercicio1/employee/EmployeeRepository.java#L18), líneas 18 a 20.
> **Por qué está mal:** el `DELETE` escrito en SQL no elimina antes los registros relacionados. MySQL lo rechaza y la API responde 500.
> **Cómo mejorarlo:** quitar `@Modifying` y `@Query`, y dejar solo `void deleteById(long id);`. Así JPA elimina primero las filas de la tabla intermedia y la cuenta.

> **Editar un empleado desde la página borra sus roles.** [EmployeeService.java](api/src/main/java/utez/edu/mx/myApi/ejercicio1/employee/EmployeeService.java#L69), líneas 69 a 72.
> **Por qué está mal:** la página no envía los roles. Al guardar el objeto recibido, JPA entiende que la lista está vacía.
> **Cómo mejorarlo:** modificar el registro encontrado:
>
> ```java
> Employee found = employeeRepository.findById(id);
> found.setFullName(employee.getFullName());
> found.seteMail(employee.geteMail());
> found.setDepartment(employee.getDepartment());
> updated = employeeRepository.save(found);
> ```

> **La página inserta los datos como HTML.** [main.js](cliente/src/js/main.js#L76), líneas 76 a 88.
> **Por qué está mal:** si alguien registra un nombre con etiquetas, el navegador las interpreta y puede ejecutar código. Es una vulnerabilidad XSS.
> **Cómo mejorarlo:** crear las celdas y asignar el dato con `textContent`:
>
> ```js
> const celda = document.createElement('td');
> celda.textContent = item.fullName;
> fila.append(celda);
> ```

> **La página no avisa cuando algo falla.** [main.js](cliente/src/js/main.js#L113), líneas 113 a 119.
> **Por qué está mal:** no revisa el código de la respuesta. Si la API responde 400 o 500, el error solo aparece en la consola.
> **Cómo mejorarlo:** comprobar `response.ok` y mostrar un mensaje.

> **Los códigos no siempre coinciden con el resultado.** [EmployeeService.java](api/src/main/java/utez/edu/mx/myApi/ejercicio1/employee/EmployeeService.java#L43), líneas 43, 88 y 121.
> **Por qué está mal:** cuando no encuentra al empleado, el cuerpo dice 404, pero el código HTTP es 400. Registrar responde 200 en lugar de 201.
> **Cómo mejorarlo:** usar `HttpStatus.NOT_FOUND` y `HttpStatus.CREATED`.

### Mejoras opcionales

- Validar los datos: hoy se acepta un empleado sin nombre ni correo.
- `findBillByEmployee`, en la línea 56 de `main.js`, usa una variable `id` que no existe. Nadie la llama; se puede quitar o recibir `id` como parámetro.
- Agregar `@CrossOrigin` a las rutas de mascotas para usarlas desde una página.
- Poner un título a la página y quitar los enlaces de ejemplo de la barra.
- El NIP y los números de tarjeta no deben guardarse ni mostrarse como texto normal.

Se probaron juntos los cambios de las cuentas, la consulta por empleado, la eliminación y los roles. Los resultados fueron los esperados.

### Configuración modificada

- Los datos de conexión se leen del archivo `.env`.
- Los datos de prueba usan nombres y correos inventados.
- Bootstrap se carga desde internet, en lugar de una copia local.

## Conceptos para repasar

- [Relaciones](../../Guia%20de%20estudio%20-%20Teoria.md#5-relaciones)
- [CORS](../../Guia%20de%20estudio%20-%20Teoria.md#11-cors)
- [HTTP](../../../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#8-http)

[Volver a los trabajos](../README.md)
