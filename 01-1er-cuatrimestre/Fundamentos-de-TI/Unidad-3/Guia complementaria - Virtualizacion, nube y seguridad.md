# Unidad 3 — Virtualización, nube y seguridad

Una computadora puede contener otras computadoras, y también puede usar las de un proveedor por Internet. En cualquiera de los casos hay que proteger los datos.

## Tabla de Contenidos

1. [Máquinas virtuales](#1-máquinas-virtuales)
2. [Crear una máquina virtual](#2-crear-una-máquina-virtual)
3. [Computación en la nube](#3-computación-en-la-nube)
4. [Qué se protege](#4-qué-se-protege)
5. [Software malicioso](#5-software-malicioso)
6. [Engaños y ataques](#6-engaños-y-ataques)
7. [Proteger cuentas y datos](#7-proteger-cuentas-y-datos)
8. [Proteger una red Wi-Fi](#8-proteger-una-red-wi-fi)
9. [Limpiar un equipo infectado](#9-limpiar-un-equipo-infectado)
10. [Preguntas tipo examen resueltas](#10-preguntas-tipo-examen-resueltas)

## 1. Máquinas virtuales

Una **máquina virtual** es una computadora creada por software. Tiene su propio sistema operativo y usa una parte del procesador, la memoria y el disco del equipo físico.

| Término | Significado |
|---|---|
| Anfitrión (*host*) | El equipo físico |
| Invitado (*guest*) | El sistema dentro de la máquina virtual |
| Hipervisor | El programa que crea las máquinas y reparte los recursos |

```mermaid
flowchart TB
    subgraph T1["Tipo 1"]
        direction TB
        H1["Hardware"] --> V1["Hipervisor"] --> A1["Máquinas virtuales"]
    end
    subgraph T2["Tipo 2"]
        direction TB
        H2["Hardware"] --> S2["Sistema operativo"] --> V2["Hipervisor"] --> A2["Máquinas virtuales"]
    end
```

| | Tipo 1 | Tipo 2 |
|---|---|---|
| Dónde funciona | Directamente sobre el hardware | Como un programa del sistema operativo |
| Rendimiento | Mayor | Menor, por la capa adicional |
| Uso común | Servidores | Práctica y pruebas |
| Ejemplos | Hyper-V, VMware ESXi | VirtualBox, VMware Workstation |

**Para qué sirve**

- Probar un sistema o programa sin arriesgar el equipo.
- Usar una aplicación que solo funciona en otro sistema.
- Aprovechar un servidor con varios sistemas separados.

Una **instantánea** (*snapshot*) guarda el estado de la máquina para volver a él. No es un respaldo: depende del mismo disco.

> Una máquina virtual también necesita actualizaciones, antivirus y licencia. Si está conectada a la red, puede infectarse y afectar a otros equipos.

Un **contenedor** es más ligero: comparte el núcleo del sistema anfitrión y solo incluye la aplicación con lo que necesita. La máquina virtual incluye un sistema completo.

## 2. Crear una máquina virtual

1. En el Administrador de tareas, pestaña **Rendimiento**, CPU, revisa que **Virtualización** esté habilitada. Si no, actívala en el BIOS o UEFI como Intel VT-x o AMD-V.
2. Instala un hipervisor y descarga la imagen ISO del sistema desde su sitio oficial.
3. Crea la máquina y asigna recursos sin dejar al anfitrión sin memoria. En un equipo con 16 GB, 4 GB para el invitado es un buen inicio.
4. Crea el disco virtual. Con tamaño **dinámico**, el archivo crece conforme se usa.
5. Elige la red:

| Modo | Resultado |
|---|---|
| NAT | Sale a Internet por medio del anfitrión. Es el más sencillo |
| Puente | Aparece en la red como otro equipo, con su propia IP |
| Solo anfitrión | Se comunica con el anfitrión, sin Internet |

6. Arranca desde la ISO e instala. Puedes seguir los pasos de [Instalación de Windows](Trabajos/1.%20instalacion-de-windows/README.md).
7. Toma una instantánea cuando todo funcione.

## 3. Computación en la nube

Es usar recursos de cómputo por la red, sin comprar ni mantener el equipo físico. Tiene cinco características:

| Característica | Significado |
|---|---|
| Autoservicio | Se contrata sin hablar con el proveedor |
| Acceso por red | Se usa desde distintos dispositivos |
| Recursos compartidos | El proveedor los reparte entre muchos clientes |
| Elasticidad | Aumentan o disminuyen según la demanda |
| Servicio medido | Se paga o controla según el uso |

**Modelos de servicio.** Cambia cuánto administra el proveedor:

| Modelo | Tú administras | Ejemplo |
|---|---|---|
| IaaS, infraestructura | Sistema operativo, programas y datos | Un servidor virtual |
| PaaS, plataforma | Tu aplicación y sus datos | Un servicio que publica tu código |
| SaaS, software | Tus datos y quién tiene acceso | Correo o documentos en línea |

**Modelos de despliegue**

| Modelo | Quién lo usa |
|---|---|
| Pública | Cualquier cliente |
| Privada | Una sola organización |
| Comunitaria | Varias organizaciones con necesidades similares |
| Híbrida | Combina dos o más de las anteriores |

> El proveedor protege sus instalaciones, pero tú decides las contraseñas y con quién se comparten los archivos. Muchas filtraciones se deben a una mala configuración del cliente.

## 4. Qué se protege

| Principio | Pregunta | Ejemplo de falla |
|---|---|---|
| Confidencialidad | ¿Solo lo ve quien debe? | Se filtra una lista de calificaciones |
| Integridad | ¿Está completo y sin cambios indebidos? | Alguien altera una calificación |
| Disponibilidad | ¿Se puede usar cuando se necesita? | El sistema cae el día de inscripción |

- **Vulnerabilidad.** Una debilidad, como un programa sin actualizar.
- **Amenaza.** Algo que puede aprovecharla.
- **Riesgo.** Qué tan probable es y cuánto daño causaría.

## 5. Software malicioso

| Tipo | Cómo se reconoce |
|---|---|
| Virus | Se une a un archivo y actúa cuando alguien lo abre |
| Gusano | Se propaga solo por la red |
| Troyano | Se presenta como un programa útil |
| Ransomware | Cifra los archivos y pide un pago |
| Spyware | Reúne información sin permiso |
| Keylogger | Registra lo que se escribe |
| Rootkit | Se oculta con privilegios altos dentro del sistema |
| Adware | Muestra publicidad no deseada |
| Botnet | Red de equipos infectados que se controla a distancia |

La diferencia más preguntada: el **virus** necesita que alguien lo ejecute y el **gusano** no.

## 6. Engaños y ataques

La **ingeniería social** ataca a las personas, no a la computadora.

| Técnica | En qué consiste |
|---|---|
| Phishing | Mensaje falso que imita a una institución |
| Spear phishing | Phishing preparado para una persona concreta |
| Vishing y smishing | El mismo engaño por llamada o por mensaje de texto |
| Acceso indebido (*tailgating*) | Entrar a un área siguiendo a alguien autorizado |
| Mirar por encima del hombro | Observar una contraseña mientras se escribe |

Señales de un mensaje falso: urgencia, amenaza o premio, remitente parecido pero no igual, enlace que lleva a otro dominio y petición de contraseñas o códigos. Ante la duda, abre el sitio escribiendo tú la dirección.

| Ataque | Qué busca |
|---|---|
| DoS y DDoS | Saturar un servicio. El segundo usa muchos equipos |
| Intermediario | Leer o cambiar la comunicación entre dos partes |
| Fuerza bruta | Probar todas las combinaciones de una contraseña |
| Diccionario | Probar palabras y contraseñas comunes |
| Suplantación (*spoofing*) | Fingir otra dirección o identidad |
| Día cero | Usar una falla que todavía no tiene corrección |

## 7. Proteger cuentas y datos

**Contraseñas.** Importa más la longitud que mezclar símbolos. La recomendación actual del NIST es de 15 caracteres o más cuando es la única protección, sin cambios periódicos obligatorios, salvo que haya indicios de robo. Usa una distinta en cada servicio, con un administrador de contraseñas.

**Autenticación multifactor (MFA).** Combina al menos dos tipos:

| Factor | Ejemplo |
|---|---|
| Algo que sabes | Contraseña o PIN |
| Algo que tienes | Teléfono o llave de seguridad |
| Algo que eres | Huella o rostro |

Contraseña y PIN no son dos factores: ambos son algo que sabes.

**Privilegio mínimo.** Cada cuenta recibe solo los permisos necesarios para su tarea.

**Cifrado y hash**

| | Se puede revertir | Uso |
|---|---|---|
| Cifrado simétrico | Sí, con la misma clave | Discos y archivos |
| Cifrado asimétrico | Sí, con una clave pública y otra privada | Intercambio de claves y firma digital |
| Hash | No | Comprobar que un archivo no cambió |

En PowerShell, `Get-FileHash programa.iso` calcula el hash SHA-256. Si coincide con el publicado por el fabricante, la descarga llegó sin cambios.

**Respaldo 3-2-1.** Tres copias de los datos, en dos medios distintos y una fuera del lugar. Contra el ransomware, una copia debe estar **desconectada**, porque también busca cifrar los respaldos que alcanza.

**Al desechar un disco.** Borrar archivos o dar formato rápido no basta. Se usa un borrado seguro, se elimina la clave si el disco estaba cifrado o se destruye físicamente.

**Otras barreras**

- **Firewall.** Permite o bloquea conexiones según reglas.
- **VPN.** Cifra el tráfico entre tu equipo y otra red. No evita el phishing ni el malware.
- **Antivirus.** Detecta archivos y comportamientos conocidos o sospechosos. Necesita estar actualizado.

## 8. Proteger una red Wi-Fi

| Seguridad | Situación |
|---|---|
| Abierta | Sin contraseña. Evítala para datos personales |
| WEP | Insegura. Se rompe en minutos |
| WPA | Obsoleta |
| WPA2 con AES | Aceptable con una contraseña larga |
| WPA3 | La recomendada. Protege mejor contra quien intenta adivinar la contraseña |

Al configurar un router:

1. Cambia la contraseña de **administrador**. Es distinta de la contraseña del Wi-Fi.
2. Elige WPA3 o, si hay equipos antiguos, el modo WPA2/WPA3.
3. Actualiza el firmware.
4. Desactiva WPS y la administración desde Internet.
5. Crea una red de invitados.

Ocultar el nombre de la red o filtrar direcciones MAC no sustituye al cifrado. El nombre se puede detectar y una MAC se puede copiar.

## 9. Limpiar un equipo infectado

1. **Identifica** los síntomas: lentitud, ventanas, programas desconocidos o archivos que no abren.
2. **Aísla** el equipo. Desconecta el cable y el Wi-Fi para que no contagie a otros.
3. **Desactiva la restauración del sistema**, porque un punto anterior puede contener el malware.
4. **Limpia.** Actualiza el antivirus y analiza, en modo seguro o sin iniciar Windows si hace falta.
5. **Actualiza** el sistema y programa análisis periódicos.
6. **Reactiva la restauración** y crea un punto nuevo.
7. **Explica** a la persona qué ocurrió y cómo evitarlo.

Después, cambia las contraseñas desde **otro equipo**. Si el malware es grave o no hay certeza de haberlo eliminado, lo más seguro es una instalación limpia y restaurar un respaldo anterior a la infección.

Con ransomware, conserva la evidencia y avisa a la persona responsable. Pagar no garantiza recuperar los archivos.

## 10. Preguntas tipo examen resueltas

Intenta responder antes de abrir la explicación.

**1. Una estudiante quiere practicar con Linux en su portátil con Windows, sin borrar nada. ¿Qué le conviene?**

- a) Un hipervisor de tipo 1
- b) Un hipervisor de tipo 2
- c) RAID 0
- d) Formatear como exFAT

<details>
<summary>Respuesta y explicación</summary>

**b) Un hipervisor de tipo 2**

1. Quiere **conservar Windows** y usarlo junto con Linux.
2. El tipo 2 se instala como un programa más.
3. Un hipervisor de tipo 1 dedicado se instala sobre el hardware y está pensado para servidores.

RAID y exFAT son temas de almacenamiento; no ejecutan otro sistema.

</details>

**2. Una empresa contrata un servidor virtual. Ella instala y actualiza el sistema operativo. ¿Qué modelo es?**

- a) SaaS
- b) PaaS
- c) IaaS
- d) Nube privada

<details>
<summary>Respuesta y explicación</summary>

**c) IaaS**

1. Pregunta clave: ¿quién administra el sistema operativo? La **empresa**.
2. En PaaS y SaaS esa tarea es del proveedor.
3. «Nube privada» describe **quién usa** la nube, no el modelo de servicio.

</details>

**3. Varios equipos de una red se infectaron sin que nadie abriera un archivo. ¿Qué tipo de malware es más probable?**

- a) Virus
- b) Troyano
- c) Adware
- d) Gusano

<details>
<summary>Respuesta y explicación</summary>

**d) Gusano**

1. Dato importante: **nadie ejecutó nada**.
2. El virus y el troyano necesitan que alguien los abra.
3. El adware se define por mostrar publicidad, no por propagarse solo.

La medida inmediata es aislar los equipos y corregir la vulnerabilidad que permitió la propagación.

</details>

**4. ¿Cuál es una autenticación de dos factores?**

- a) Contraseña y PIN
- b) Huella y rostro
- c) Contraseña y código de una aplicación
- d) Dos contraseñas distintas

<details>
<summary>Respuesta y explicación</summary>

**c) Contraseña y código de una aplicación**

1. Clasifica cada elemento: la contraseña es algo que **sabes** y el teléfono que genera el código es algo que **tienes**.
2. En a) y d), todo es algo que sabes. En b), todo es algo que eres.
3. Cuenta el número de **tipos**, no de pasos.

</details>

**5. Un equipo muestra un mensaje que pide dinero para recuperar los archivos. ¿Qué se hace primero?**

- a) Desconectarlo de la red
- b) Pagar
- c) Conectar el disco de respaldo
- d) Restaurar los archivos

<details>
<summary>Respuesta y explicación</summary>

**a) Desconectarlo de la red**

1. El ransomware puede seguir cifrando carpetas compartidas. Lo urgente es **contener**.
2. Conectar el respaldo en ese momento lo expone al mismo ataque.
3. La restauración llega después de limpiar. Pagar no garantiza nada.

</details>

**6. ¿Qué configuración protege mejor el Wi-Fi de una casa con equipos recientes?**

- a) WEP con contraseña larga
- b) Red abierta con nombre oculto
- c) WPA3 con contraseña larga
- d) Red abierta con filtro de MAC

<details>
<summary>Respuesta y explicación</summary>

**c) WPA3 con contraseña larga**

1. Descarta las que no cifran: b) y d). Cualquiera cerca puede leer el tráfico que no esté protegido por otro medio.
2. WEP cifra, pero su diseño está roto. Una contraseña larga no lo corrige.
3. WPA3 cifra y dificulta adivinar la contraseña.

</details>

**7. Descargaste una ISO y su hash no coincide con el publicado. ¿Qué significa?**

- a) El archivo está cifrado
- b) El disco usa GPT
- c) Falta la licencia
- d) El archivo no es idéntico al original

<details>
<summary>Respuesta y explicación</summary>

**d) El archivo no es idéntico al original**

1. Un mismo archivo siempre produce el mismo hash. Un cambio mínimo produce otro distinto.
2. La causa puede ser una descarga incompleta, otra versión o una modificación maliciosa.
3. No lo uses. Descárgalo de nuevo del sitio oficial y vuelve a comparar.

</details>

**8. Una persona guarda sus fotos en la computadora y en un disco externo que siempre está conectado. ¿Cumple 3-2-1?**

- a) Sí, porque hay dos medios
- b) No, falta una copia y ninguna está fuera
- c) Sí, porque el disco es externo
- d) No, porque debe usar RAID

<details>
<summary>Respuesta y explicación</summary>

**b) No, falta una copia y ninguna está fuera**

1. **3** copias: hay dos. No cumple.
2. **2** medios: computadora y disco externo. Cumple.
3. **1** fuera del lugar: ninguna. No cumple.

Además, un ransomware alcanzaría el disco conectado. Se resuelve con una copia en la nube o en otro sitio y desconectando el disco al terminar.

</details>

## Para profundizar

- [Definición de computación en la nube, del NIST](https://csrc.nist.gov/pubs/sp/800/145/final)
- [Hyper-V, en Microsoft Learn](https://learn.microsoft.com/en-us/windows-server/virtualization/hyper-v/overview)
- [Reconocer y reportar phishing, de CISA](https://www.cisa.gov/secure-our-world/recognize-and-report-phishing)
- [Guía contra ransomware, de CISA](https://www.cisa.gov/stopransomware/ransomware-guide)
- [Recomendaciones de contraseñas, del NIST](https://pages.nist.gov/800-63-4/sp800-63b.html)
- [Seguridad de Wi-Fi, de Wi-Fi Alliance](https://www.wi-fi.org/discover-wi-fi/security)

[Volver a la guía de la unidad](Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../README.md)
