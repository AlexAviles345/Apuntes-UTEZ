# Aviso de privacidad

Aviso de privacidad de una aplicación inventada de telemedicina, que da seguimiento a pacientes con enfermedades crónicas. Es un trabajo en equipo.

## Objetivo

Redactar un aviso que informe qué datos se piden, para qué se usan y cómo puede la persona ejercer sus derechos. El objetivo se deduce del documento.

Se compara con los seis puntos que pide el [artículo 15 de la Ley Federal vigente](../../Guia%20de%20estudio%20-%20Teoria.md#el-aviso-de-privacidad):

| Punto | Dónde está | Estado |
|---|---|---|
| Identidad y domicilio del responsable | «Responsable y domicilio» | Cumple |
| Datos que se tratan, señalando los sensibles | «Datos personales recabados» | Cumple |
| Finalidades, separando las que necesitan consentimiento | «Finalidad del tratamiento de datos» | Cumple parcialmente |
| Opciones para limitar el uso | «Revocación del consentimiento y limitación de uso» | Cumple |
| Cómo ejercer los derechos ARCO | «Derechos ARCO» | Cumple parcialmente |
| Cómo se avisan los cambios | «Modificaciones al aviso de privacidad» | Cumple |

## Cómo funciona

```mermaid
flowchart LR
    P["Paciente"] -->|"lee el aviso y da su consentimiento"| A["Aplicación"]
    A -->|"datos de salud"| M["Personal médico"]
    A -->|"datos de pago"| B["Servicio de pagos"]
    A -->|"solo con consentimiento"| L["Laboratorios y farmacias"]
    P -->|"solicitud ARCO"| A
```

## Archivos

- [Aviso de privacidad](Aviso%20de%20privacidad.md): el texto del trabajo. Se cambiaron el domicilio y el correo por otros inventados. Lo demás se conserva, también sus errores.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** lectura del texto contra la ley vigente, publicada el 20 de marzo de 2025. No es una asesoría legal.

### Lo que está bien

- Separa los datos de salud y los reconoce como sensibles.
- Explica la ubicación como opcional y dice para qué se usa.
- Enumera a quién se transfieren los datos.
- Advierte qué pasa si la persona retira su consentimiento.

### Errores y cómo corregirlos

> **Cita la ley equivocada.** [Aviso de privacidad.md](Aviso%20de%20privacidad.md?plain=1#L53), línea 53.
> **Por qué está mal:** la ley de «Sujetos Obligados» es para el sector público. La responsable es una empresa privada. Además, el nombre está mezclado: esa ley es *General*, no *Federal*.
> **Cómo mejorarlo:** «Conforme a la Ley Federal de Protección de Datos Personales en Posesión de los Particulares, usted tiene derecho a…».

> **Da por aceptados los datos de salud al registrarse.** [Aviso de privacidad.md](Aviso%20de%20privacidad.md?plain=1#L76), línea 76.
> **Por qué está mal:** los datos sensibles necesitan consentimiento expreso y por escrito, con firma o un mecanismo de autenticación (artículo 8). También contradice la línea 27, que sí promete un consentimiento que se pueda acreditar.
> **Cómo mejorarlo:** pedirlo por separado en el registro, con una casilla sin marcar: «Doy mi consentimiento expreso para que se traten mis datos de salud», y confirmarlo con un código enviado a la persona. Los datos de tarjeta también necesitan consentimiento expreso (artículo 7).

> **No separa las finalidades.** [Aviso de privacidad.md](Aviso%20de%20privacidad.md?plain=1#L31-L38), líneas 31 a 38.
> **Por qué está mal:** la ley pide distinguir cuáles necesitan consentimiento. «Mejorar la plataforma» no es indispensable para atender a la persona, y aquí parece obligatorio.
> **Cómo mejorarlo:** hacer dos listas. *Necesarias para el servicio:* consultas, citas, pagos. *Opcionales:* mejorar la plataforma y elaborar estadísticas, con una casilla para negarse.

> **No dice los plazos.** [Aviso de privacidad.md](Aviso%20de%20privacidad.md?plain=1#L60), línea 60.
> **Por qué está mal:** la persona no sabe cuánto esperar.
> **Cómo mejorarlo:** «Le responderemos en un máximo de 20 días. Si su solicitud procede, la cumpliremos en los 15 días siguientes».

> **Falta aceptar o rechazar las transferencias.** [Aviso de privacidad.md](Aviso%20de%20privacidad.md?plain=1#L42-L49), líneas 42 a 49.
> **Por qué está mal:** el artículo 35 pide una cláusula en la que la persona indique si acepta que sus datos se transfieran.
> **Cómo mejorarlo:** agregar la opción para laboratorios y farmacias, que son los que dependen de su consentimiento.

### Mejoras opcionales

- Agregar la fecha de última actualización.
- Decir cuánto tiempo se guardan los datos. El expediente clínico tiene un plazo mínimo propio.
- Explicar qué pasa con pacientes menores de edad.
- No guardar los datos de la tarjeta: basta con el identificador que devuelve el servicio de pagos.
- Preparar una versión simplificada para la pantalla de registro.

## Conceptos para repasar

- Diferencia entre la Ley Federal y la Ley General
- Dato personal y dato sensible
- Consentimiento tácito y expreso
- Derechos ARCO

[Volver a los trabajos](../README.md)
