# Cifrado y encriptación

Investigación individual sobre cómo se protege la información para que solo la lea quien debe.

## Objetivo

El objetivo se deduce del contenido: definir cifrado, encriptado y desencriptado.

| Requisito | Estado |
|---|---|
| Qué es cifrar y para qué sirve | Cumple |
| Tipos de cifrado | Cumple |
| Qué es descifrar | Cumple parcialmente |

## Contenido

### Cifrar

Es transformar un mensaje legible en otro que no se entiende, usando un algoritmo y una **clave**. Quien tiene la clave correcta puede recuperar el mensaje.

```mermaid
flowchart LR
    A[Texto claro] -->|algoritmo + clave| B[Texto cifrado]
    B -->|algoritmo + clave| C[Texto claro]
```

El algoritmo es público y se puede estudiar. Lo único secreto debe ser la clave. Esta idea se conoce como principio de Kerckhoffs.

| Estado de los datos | Qué significa | Ejemplo de protección |
|---|---|---|
| **En reposo** | Guardados en un disco o una base de datos | Cifrado del disco |
| **En tránsito** | Viajan por la red | HTTPS |

### Simétrico y asimétrico

| | Simétrico | Asimétrico |
|---|---|---|
| Claves | La misma para cifrar y descifrar | Pública para cifrar, privada para descifrar |
| Ventaja | Es rápido, sirve para muchos datos | No hace falta compartir un secreto |
| Desventaja | Hay que entregar la clave por un medio seguro | Es lento |
| Ejemplos | AES, ChaCha20 | RSA, ElGamal |

La **firma digital** usa el par al revés: se firma con la clave privada y cualquiera comprueba con la pública. Demuestra quién envió el mensaje y que no cambió.

### Descifrar y romper un cifrado

| | Descifrar | Romper el cifrado (criptoanálisis) |
|---|---|---|
| Quién | Quien tiene la clave | Quien no la tiene |
| Cómo | Aplica el algoritmo con la clave | Fuerza bruta, errores del algoritmo o claves mal protegidas |

Probar todas las claves de AES-256 no es posible en la práctica: son 2²⁵⁶ combinaciones. Los ataques reales buscan contraseñas débiles o claves publicadas por descuido, por ejemplo en un repositorio.

## Ejemplos

### Cifrar y descifrar con AES

```java
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;

public class Cifrado {
    public static void main(String[] args) throws Exception {
        KeyGenerator generador = KeyGenerator.getInstance("AES");
        generador.init(256);
        SecretKey clave = generador.generateKey();

        byte[] iv = new byte[12];
        new SecureRandom().nextBytes(iv);

        Cipher aes = Cipher.getInstance("AES/GCM/NoPadding");
        aes.init(Cipher.ENCRYPT_MODE, clave, new GCMParameterSpec(128, iv));
        byte[] cifrado = aes.doFinal("Nos vemos a las 5".getBytes(StandardCharsets.UTF_8));
        System.out.println(Base64.getEncoder().encodeToString(cifrado));

        aes.init(Cipher.DECRYPT_MODE, clave, new GCMParameterSpec(128, iv));
        System.out.println(new String(aes.doFinal(cifrado), StandardCharsets.UTF_8));
    }
}
```

```text
YrVArIQjw8ldxW4CX0n/UnIKEwYgNyKOuybpLWcoabye
Nos vemos a las 5
```

La primera línea cambia en cada ejecución, porque la clave y el valor inicial (`iv`) son aleatorios. El modo GCM también detecta si alguien modificó el mensaje. Nunca se debe repetir el mismo `iv` con la misma clave.

### Guardar una contraseña

Las contraseñas no se cifran. Se guarda un **hash lento con sal**: un valor que no se puede revertir, distinto para cada persona y costoso de calcular.

```java
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

public class Claves {
    private static final int VUELTAS = 600_000;

    static String proteger(String contrasena) throws Exception {
        byte[] sal = new byte[16];
        new SecureRandom().nextBytes(sal);
        Base64.Encoder b64 = Base64.getEncoder();
        return b64.encodeToString(sal) + ":" + b64.encodeToString(calcular(contrasena, sal));
    }

    static boolean coincide(String contrasena, String guardada) throws Exception {
        String[] partes = guardada.split(":");
        byte[] sal = Base64.getDecoder().decode(partes[0]);
        byte[] esperado = Base64.getDecoder().decode(partes[1]);
        return MessageDigest.isEqual(esperado, calcular(contrasena, sal));
    }

    private static byte[] calcular(String contrasena, byte[] sal) throws Exception {
        PBEKeySpec datos = new PBEKeySpec(contrasena.toCharArray(), sal, VUELTAS, 256);
        return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(datos).getEncoded();
    }

    public static void main(String[] args) throws Exception {
        String guardada = proteger("Clave-de-ejemplo1");
        System.out.println(guardada.length() + " caracteres");
        System.out.println(coincide("Clave-de-ejemplo1", guardada));
        System.out.println(coincide("otra", guardada));
    }
}
```

```text
69 caracteres
true
false
```

- La **sal** es un valor aleatorio que evita que dos contraseñas iguales tengan el mismo hash.
- Las 600 000 vueltas hacen lento cada intento de adivinar.
- La columna de la base de datos necesita espacio para el resultado. `VARCHAR(50)` no alcanza, `VARCHAR(255)` sí.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Los tipos de cifrado están bien explicados. Separa dos términos que son sinónimos y mezcla descifrar con atacar.
**Comprobado con:** comparación con la documentación de Java y de OWASP, y ejecución de los dos programas con Java 17.

### Lo que está bien

- Distingue datos en reposo y en tránsito.
- Explica con claridad la diferencia entre clave pública y privada.

### Errores y cómo corregirlos

> **Presenta «cifrado» y «encriptado» como dos conceptos.**
> **Por qué está mal:** son sinónimos y las dos definiciones dicen lo mismo. Quien lo lee busca una diferencia que no existe.
> **Cómo mejorarlo:** explicarlo una vez y usar el espacio para la diferencia que sí importa: [cifrado, hash y codificación](../../Guia%20de%20estudio%20-%20Teoria.md#8-cifrado-hash-y-codificación).

> **Incluye la fuerza bruta y el criptoanálisis entre los métodos para desencriptar.**
> **Por qué está mal:** descifrar es la operación normal de quien tiene la clave. Los otros dos son ataques para obtener el mensaje sin ella.
> **Cómo mejorarlo:** separarlos, como en la tabla de arriba.

### Mejoras opcionales

- Nombrar algoritmos concretos. Sin ellos no se puede llevar la teoría al código.
- Agregar las fuentes consultadas.

## Conceptos para repasar

- [Cifrado, hash y codificación](../../Guia%20de%20estudio%20-%20Teoria.md#8-cifrado-hash-y-codificación)
- [El protocolo HTTP](../../Guia%20de%20estudio%20-%20Teoria.md#2-el-protocolo-http)
- [CRUD de usuarios con foto](../../../Unidad-3/Trabajos/5.%20crud-usuarios-con-foto/README.md), que guarda contraseñas sin protección

[Volver a los trabajos](../README.md)
