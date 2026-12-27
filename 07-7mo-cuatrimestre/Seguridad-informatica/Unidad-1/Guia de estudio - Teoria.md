# Fundamentos de seguridad, cifrado y marco legal

Qué se protege, de qué se protege, cómo funciona el cifrado y qué leyes mexicanas hay que cumplir al manejar datos de personas.

## Tabla de Contenidos

1. [Por qué importa](#1-por-qué-importa)
2. [Tres términos que se confunden](#2-tres-términos-que-se-confunden)
3. [Confidencialidad, integridad y disponibilidad](#3-confidencialidad-integridad-y-disponibilidad)
4. [Amenazas comunes](#4-amenazas-comunes)
5. [Cifrar y descifrar](#5-cifrar-y-descifrar)
6. [Cifrado simétrico](#6-cifrado-simétrico)
7. [Cifrado asimétrico](#7-cifrado-asimétrico)
8. [Cuál usar](#8-cuál-usar)
9. [Buenas prácticas de cifrado](#9-buenas-prácticas-de-cifrado)
10. [Protección de datos personales en México](#10-protección-de-datos-personales-en-méxico)
11. [Otras leyes y normas](#11-otras-leyes-y-normas)
12. [Glosario](#12-glosario)
13. [Preguntas de repaso](#13-preguntas-de-repaso)
14. [Para profundizar](#14-para-profundizar)

---

## 1. Por qué importa

Un ciberataque no afecta solo a empresas grandes. Las pequeñas suelen ser un blanco fácil por cuatro razones:

- No tienen una persona dedicada a la seguridad.
- Usan programas sin actualizar y contraseñas repetidas.
- No hacen respaldos, o los guardan en el mismo equipo.
- Creen que nadie se fijaría en ellas. Muchos ataques son automáticos: prueban miles de sistemas sin elegir a quién.

Las consecuencias van más allá del dinero: detener la operación, perder información, dañar la confianza de los clientes y recibir multas por no proteger datos personales.

---

## 2. Tres términos que se confunden

| | Seguridad de la información | Seguridad informática | Ciberseguridad |
|---|---|---|---|
| **Qué protege** | La información en cualquier formato: digital, papel o hablada | Los sistemas: equipos, programas y red | Los sistemas y datos conectados, frente a ataques |
| **De qué** | De cualquier riesgo, incluso un incendio o un descuido | De fallas, errores y accesos indebidos, internos o externos | De ataques en el ciberespacio |
| **Ejemplo** | Guardar expedientes de papel bajo llave | Asegurar un servidor y la red interna | Detener *phishing* o un ataque DDoS |

La primera es la más amplia. Las otras dos se enfocan en la parte tecnológica y comparten mucho terreno.

**Ejemplo:** una clínica pierde una libreta con diagnósticos. No hubo computadoras ni ataque, pero sí un problema de seguridad de la información.

---

## 3. Confidencialidad, integridad y disponibilidad

Son los tres objetivos de la seguridad. Se conocen como **CID**.

| Objetivo | Qué significa | Cómo se pierde | Cómo se protege |
|---|---|---|---|
| **Confidencialidad** | Solo accede quien tiene permiso | Alguien lee la base de datos de clientes | Cifrado, permisos, MFA |
| **Integridad** | El dato no cambia sin autorización | Alguien modifica el monto de un pago | Hash, HMAC, firma digital |
| **Disponibilidad** | Se puede usar cuando se necesita | El sitio cae por un ataque o una falla | Respaldos, equipos de reserva, monitoreo |

Cifrar ayuda sobre todo con la primera. **Que un mensaje esté cifrado no garantiza que nadie lo haya modificado**: eso depende del modo de cifrado, como se ve en la [sección 6](#6-cifrado-simétrico).

---

## 4. Amenazas comunes

| Amenaza | Qué hace | Primera defensa |
|---|---|---|
| ***Malware*** | Programa dañino: virus, troyano, espía | Actualizar, no instalar de sitios desconocidos |
| ***Ransomware*** | Cifra los archivos y pide un rescate | Respaldos separados y probados |
| ***Phishing*** | Se hace pasar por alguien de confianza para robar datos | Revisar el dominio, usar MFA |
| **DDoS** | Satura un servicio desde muchos equipos | Filtrado de tráfico y servicios de mitigación |
| **Fuerza bruta** | Prueba contraseñas hasta acertar | Límite de intentos y contraseñas largas |

---

## 5. Cifrar y descifrar

- **Cifrar:** convertir un texto legible en uno ilegible con un algoritmo y una clave.
- **Descifrar:** recuperar el texto original con la clave correcta.

```mermaid
flowchart LR
    A["Texto original"] -->|"algoritmo + clave"| B["Texto cifrado"]
    B -->|"algoritmo + clave"| C["Texto original"]
```

El algoritmo es público. **Lo que se mantiene en secreto es la clave.** Un sistema que solo es seguro porque nadie conoce su método deja de serlo en cuanto alguien lo descubre.

No confundas tres operaciones parecidas:

| Operación | ¿Se puede revertir? | ¿Usa clave? | Sirve para |
|---|---|---|---|
| **Codificar** (Base64) | Sí, cualquiera puede | No | Transportar datos. No protege nada |
| **Cifrar** (AES, RSA) | Sí, con la clave | Sí | Que otros no lean el contenido |
| **Hash** (SHA-256) | No | No | Detectar cambios |

---

## 6. Cifrado simétrico

Usa **la misma clave** para cifrar y descifrar.

```mermaid
flowchart LR
    A["Ana"] -->|"cifra con la clave K"| M["Mensaje cifrado"]
    M -->|"descifra con la clave K"| B["Luis"]
```

| Algoritmo | Clave | Situación |
|---|---|---|
| **AES** | 128, 192 o 256 bits | Es el estándar actual |
| **ChaCha20-Poly1305** | 256 bits | Actual. Rápido en equipos sin soporte para AES |
| **3DES** | Hasta 168 bits | Retirado. No usar en sistemas nuevos |
| **Blowfish** | 32 a 448 bits | Antiguo. Sus bloques de 64 bits son pequeños para cifrar muchos datos |
| **DES** | 56 bits | Obsoleto. Se rompe probando todas las claves |

### El modo también importa

AES cifra bloques de 16 bytes. El **modo** decide cómo se unen los bloques:

| Modo | Oculta el contenido | Detecta cambios | Recomendación |
|---|---|---|---|
| ECB | Mal: bloques iguales dan resultados iguales | No | No usarlo |
| CBC, CTR | Sí | No | Necesitan un HMAC aparte |
| **GCM** | Sí | Sí | El recomendado |

### Ejemplo en Python

Instala la biblioteca con `pip install cryptography`.

```python
import os
from cryptography.hazmat.primitives.ciphers.aead import AESGCM

clave = AESGCM.generate_key(bit_length=256)  # secreta: no se escribe en el código
nonce = os.urandom(12)                       # distinto en cada mensaje, no es secreto

cifrado = AESGCM(clave).encrypt(nonce, "Pago de 100 pesos".encode("utf-8"), None)
print(cifrado.hex())

original = AESGCM(clave).decrypt(nonce, cifrado, None)
print(original.decode("utf-8"))              # Pago de 100 pesos
```

Si alguien cambia un solo byte de `cifrado`, `decrypt` lanza `InvalidTag` en vez de devolver un texto alterado.

El *nonce* se envía junto con el mensaje. **Nunca se repite con la misma clave**: hacerlo rompe la protección de GCM.

---

## 7. Cifrado asimétrico

Usa un **par de claves** relacionadas:

- La **pública** se reparte a cualquiera.
- La **privada** solo la tiene su dueño.

```mermaid
flowchart LR
    A["Ana"] -->|"cifra con la clave pública de Luis"| M["Mensaje cifrado"]
    M -->|"descifra con la clave privada de Luis"| B["Luis"]
```

Para escribirle a Luis necesitas su clave **pública**. La privada nunca se comparte.

| Algoritmo | Para qué | Notas |
|---|---|---|
| **RSA** | Cifrar mensajes cortos y firmar | Mínimo 2048 bits |
| **Curva elíptica (ECC)** | Firmar y acordar claves | Claves más cortas con la misma seguridad |
| **Diffie-Hellman** | Acordar una clave entre dos partes | No cifra mensajes: crea una clave común |

### Ejemplo en Python

```python
from cryptography.hazmat.primitives import hashes
from cryptography.hazmat.primitives.asymmetric import padding, rsa

privada = rsa.generate_private_key(public_exponent=65537, key_size=2048)
publica = privada.public_key()

oaep = padding.OAEP(
    mgf=padding.MGF1(hashes.SHA256()), algorithm=hashes.SHA256(), label=None
)

cifrado = publica.encrypt("Hola, Luis".encode("utf-8"), oaep)
print(len(cifrado))                                     # 256 bytes para 10 letras
print(privada.decrypt(cifrado, oaep).decode("utf-8"))   # Hola, Luis
```

RSA de 2048 bits con este relleno cifra como máximo **190 bytes** por operación. No está hecho para archivos ni mensajes largos.

### Firma digital

Las mismas claves se usan al revés para comprobar quién envió algo:

| | Cifrar | Firmar |
|---|---|---|
| Quien envía usa | La clave pública del destinatario | Su propia clave privada |
| Quien recibe usa | Su clave privada | La clave pública de quien envía |
| Se logra | Que nadie más lea | Saber quién lo envió y que no cambió |

```python
from cryptography.hazmat.primitives import hashes
from cryptography.hazmat.primitives.asymmetric import padding, rsa

privada = rsa.generate_private_key(public_exponent=65537, key_size=2048)
pss = padding.PSS(mgf=padding.MGF1(hashes.SHA256()), salt_length=padding.PSS.MAX_LENGTH)

mensaje = b"Autorizo el pago"
firma = privada.sign(mensaje, pss, hashes.SHA256())

privada.public_key().verify(firma, mensaje, pss, hashes.SHA256())  # no lanza error
print("Firma válida")
```

Falta un detalle: **¿cómo sabes que esa clave pública es de Luis y no de un atacante?** Para eso existen los certificados. Un sitio con HTTPS presenta uno firmado por una autoridad en la que confía el navegador.

---

## 8. Cuál usar

| | Simétrico | Asimétrico |
|---|---|---|
| Claves | Una, compartida | Un par: pública y privada |
| Velocidad | Alta | Baja |
| Tamaño de los datos | Cualquiera | Muy pequeño |
| Problema principal | Entregar la clave sin que otro la vea | Confirmar de quién es la clave pública |
| Si se filtra la clave | Se lee todo lo cifrado con ella | Si es la pública, no pasa nada. Si es la privada, se lee todo |

Ninguno es «más seguro» que el otro: resuelven problemas distintos. En la práctica **se combinan**. Se llama **cifrado híbrido** y es la idea detrás de HTTPS y de las aplicaciones de mensajería:

```mermaid
sequenceDiagram
    participant A as Ana
    participant L as Luis
    L->>A: Clave pública de Luis
    A->>A: Crea una clave AES al azar
    A->>L: Clave AES, cifrada con la pública de Luis
    L->>L: La descifra con su clave privada
    A->>L: Mensajes cifrados con AES
    L->>A: Mensajes cifrados con AES
```

El asimétrico entrega la clave. El simétrico cifra los mensajes.

---

## 9. Buenas prácticas de cifrado

1. **Usa algoritmos actuales.** AES con 128 bits ya es seguro. Con 256 hay más margen.
2. **No inventes tu propio cifrado.** Usa una biblioteca conocida.
3. **Guarda las claves fuera del código.** En variables de entorno o en un gestor de secretos.
4. **Cambia las claves cada cierto tiempo**, y de inmediato si se filtran. Así, una clave robada abre menos información.
5. **Cifra los datos en reposo** (discos, bases, respaldos) **y en tránsito** (HTTPS).
6. **Las contraseñas no se cifran: se guardan con un hash lento** como Argon2id, scrypt o bcrypt. Está en la [Unidad 2](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#6-guardar-contraseñas).
7. **Activa la autenticación multifactor (MFA).** Una contraseña robada no basta para entrar.
8. **Registra y revisa** quién usa las claves.

---

## 10. Protección de datos personales en México

Un **dato personal** es cualquier información sobre una persona física identificada o que se pueda identificar: nombre, correo, CURP, voz o ubicación.

Un **dato sensible** toca lo más íntimo o puede causar discriminación: salud, religión, origen étnico, opinión política o preferencia sexual. Pide más protección.

### Dos leyes, según quién tenga los datos

| | Ley Federal | Ley General |
|---|---|---|
| **Nombre** | Ley Federal de Protección de Datos Personales en Posesión de los Particulares | Ley General de Protección de Datos Personales en Posesión de Sujetos Obligados |
| **Quién la cumple** | Empresas y personas: tiendas, bancos, clínicas privadas, aplicaciones | Sector público: gobiernos, universidades públicas, partidos, organismos |
| **Primera versión** | 5 de julio de 2010 | 26 de enero de 2017 |
| **Versión vigente** | 20 de marzo de 2025 | 20 de marzo de 2025 |

**Las dos se reemplazaron en 2025.** Mucho material todavía cita las de 2010 y 2017. También desapareció el INAI. Ahora vigila la **Secretaría Anticorrupción y Buen Gobierno**.

### Cómo se llegó aquí

| Año | Qué cambió |
|---|---|
| 2002 | Ley de transparencia federal: primeras reglas sobre datos en manos del gobierno |
| 2007 | La reforma al artículo 6.º pide proteger la vida privada y los datos personales |
| 2009 | El artículo 16 reconoce la protección de datos como un derecho propio |
| 2010 | Ley Federal para particulares |
| 2014 | Otra reforma ordena una ley general para el sector público |
| 2017 | Ley General para sujetos obligados |
| 2025 | Se publican leyes nuevas que reemplazan a las dos anteriores |

### Derechos ARCO

| Derecho | Qué permite | Ejemplo |
|---|---|---|
| **Acceso** | Saber qué datos tienen de ti y para qué | Pedir una copia de tu expediente |
| **Rectificación** | Corregir lo incorrecto o incompleto | Cambiar un domicilio equivocado |
| **Cancelación** | Pedir que se eliminen | Cerrar una cuenta y borrar sus datos |
| **Oposición** | Pedir que dejen de usarlos para algo | No recibir publicidad |

En la Ley Federal, el responsable tiene hasta **20 días** para responder y otros **15** para cumplir si la solicitud procede. Cada plazo se puede ampliar una vez. La cancelación no es inmediata: los datos pasan antes por un periodo de bloqueo.

### El aviso de privacidad

Es el documento que informa qué se hará con los datos. El artículo 15 de la Ley Federal pide, como mínimo:

1. Identidad y domicilio del responsable.
2. Datos que se van a tratar, señalando cuáles son sensibles.
3. Finalidades, separando las que necesitan consentimiento.
4. Opciones para limitar el uso o la divulgación.
5. Cómo ejercer los derechos ARCO.
6. Cómo se avisará si el aviso cambia.

En un formulario web se puede mostrar una versión simplificada con los puntos 1 a 4 y el enlace al aviso completo.

### Consentimiento

| Tipo de dato | Consentimiento |
|---|---|
| General | Basta el tácito: se mostró el aviso y la persona no se opuso |
| Financiero o patrimonial | Expreso |
| Sensible | Expreso y por escrito, con firma autógrafa, firma electrónica o un mecanismo de autenticación |

Hay excepciones, por ejemplo una emergencia médica o una obligación legal.

### Sanciones de la Ley Federal

| Caso | Sanción |
|---|---|
| Faltas del primer grupo, como un aviso de privacidad incompleto | Multa de 100 a 160,000 veces la UMA |
| Faltas del segundo grupo, como no guardar confidencialidad o vulnerar la seguridad | Multa de 200 a 320,000 veces la UMA |
| Faltas con datos sensibles | Pueden aumentar hasta dos veces |
| Provocar una vulneración con ánimo de lucro, teniendo acceso autorizado | De 3 meses a 3 años de prisión |
| Tratar datos con engaño para obtener un lucro indebido | De 6 meses a 5 años de prisión |

La **UMA** es la Unidad de Medida y Actualización. Su valor cambia cada año.

### Caso: un hospital público

Una persona llega a consulta y entrega su nombre, CURP, domicilio, antecedentes y estudios. Como el hospital es público, aplica la **Ley General**. En una clínica privada aplicaría la **Ley Federal**.

El hospital debe:

- Informar con un aviso de privacidad para qué usará los datos.
- Usarlos solo con fines médicos y administrativos, no comerciales.
- Limitar el acceso: quien da las citas no necesita ver los diagnósticos.
- Atender las solicitudes ARCO.

### Qué cambia al programar

- **Pide solo lo necesario.** Un dato que no guardas no se puede filtrar.
- **No uses datos reales en pruebas** ni en capturas de pantalla.
- **Guarda la fecha y la versión del aviso** que aceptó cada persona.
- **Prevé cómo exportar, corregir y borrar** los datos de alguien.

---

## 11. Otras leyes y normas

| Norma | Qué hace | Por qué importa en software |
|---|---|---|
| **Ley Federal del Derecho de Autor** (LFDA) | Protege obras literarias y artísticas, incluidos los programas de cómputo | El código está protegido desde que se escribe. El registro en INDAUTOR sirve como prueba |
| **Ley Federal de Protección a la Propiedad Industrial** (LFPPI) | Protege marcas, patentes, modelos de utilidad, diseños y secretos industriales | El nombre y el logotipo de una app se registran como marca ante el IMPI |
| **Código Penal Federal**, artículos 211 bis 1 a 211 bis 7 | Castiga entrar, copiar o dañar sistemas protegidos sin autorización | Probar la seguridad de un sistema ajeno sin permiso es delito |
| **Convenio de Berna** | Protege obras entre países sin trámites previos | Tu código también está protegido en el extranjero |

### ¿Y una ley de ciberseguridad?

Se han presentado varias iniciativas para crearla. Proponen definir delitos informáticos, coordinar la respuesta a incidentes y tener una autoridad especializada. **Una iniciativa no es una ley**: antes de citarla, confirma en el [Diario Oficial de la Federación](https://dof.gob.mx/) si ya se publicó.

### Normas técnicas

No son leyes. Se adoptan por decisión propia o porque un contrato lo pide.

| Norma | De qué trata |
|---|---|
| **ISO/IEC 27001** | Gestión de la seguridad de la información |
| **ISO 9001** | Gestión de la calidad, en cualquier tipo de empresa |
| **NMX-I-9126** | Calidad del software. Viene de ISO/IEC 9126, que ya fue reemplazada por ISO/IEC 25010 |

---

## 12. Glosario

| Término | Significado |
|---|---|
| **Activo** | Algo con valor que se quiere proteger |
| **Vulnerabilidad** | Una debilidad: un programa sin actualizar |
| **Amenaza** | Lo que puede aprovechar esa debilidad |
| **Riesgo** | Qué tan probable es y cuánto daño causaría |
| **Clave** | Dato que usa el algoritmo para cifrar o descifrar |
| ***Nonce*** | Número que se usa una sola vez con cada clave |
| **HMAC** | Código que comprueba que un mensaje no cambió y que lo creó alguien con la clave |
| **MFA** | Pedir dos o más pruebas de identidad de distinto tipo |
| **Responsable** | Quien decide para qué se usan los datos personales |
| **Titular** | La persona a la que pertenecen los datos |

---

## 13. Preguntas de repaso

<details>
<summary>¿Qué diferencia hay entre seguridad de la información y seguridad informática?</summary>

La primera protege la información en cualquier formato, también en papel o hablada. La segunda se enfoca en equipos, programas y redes.
</details>

<details>
<summary>Un atacante consigue la clave pública de tu servidor. ¿Qué puede hacer?</summary>

Cifrar mensajes para el servidor y comprobar sus firmas. No puede descifrar nada. La clave pública está hecha para repartirse.
</details>

<details>
<summary>¿Por qué no se cifra un video completo con RSA?</summary>

Porque RSA es lento y solo cifra unos cuantos bytes por operación. Se cifra el video con AES y la clave de AES con RSA.
</details>

<details>
<summary>Un mensaje va cifrado con AES-CTR. ¿Es seguro que nadie lo modificó?</summary>

No. CTR oculta el contenido, pero permite cambiar bits sin que se note. Hace falta GCM o agregar un HMAC.
</details>

<details>
<summary>Una clínica privada escribe su aviso de privacidad. ¿Qué ley debe citar?</summary>

La Ley Federal de Protección de Datos Personales en Posesión de los Particulares. La Ley General es para el sector público.
</details>

<details>
<summary>Una app guarda diagnósticos médicos y dice «al registrarte aceptas». ¿Es suficiente?</summary>

No. Los datos de salud son sensibles y necesitan consentimiento expreso y por escrito, con firma o un mecanismo de autenticación.
</details>

<details>
<summary>¿Por qué DES ya no se usa?</summary>

Porque su clave tiene 56 bits. Un equipo actual puede probar todas las combinaciones.
</details>

---

## 14. Para profundizar

- [Ley Federal de Protección de Datos Personales en Posesión de los Particulares](https://www.diputados.gob.mx/LeyesBiblio/pdf/LFPDPPP.pdf), texto vigente.
- [Ley General de Protección de Datos Personales en Posesión de Sujetos Obligados](https://www.diputados.gob.mx/LeyesBiblio/pdf/LGPDPPSO.pdf), texto vigente.
- [Documentación de cryptography](https://cryptography.io/en/latest/), la biblioteca de los ejemplos, en inglés.
- [Guía de OWASP para guardar información cifrada](https://cheatsheetseries.owasp.org/cheatsheets/Cryptographic_Storage_Cheat_Sheet.html), en inglés.

[Trabajos de la unidad](Trabajos/README.md) · [Siguiente unidad](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../README.md)
