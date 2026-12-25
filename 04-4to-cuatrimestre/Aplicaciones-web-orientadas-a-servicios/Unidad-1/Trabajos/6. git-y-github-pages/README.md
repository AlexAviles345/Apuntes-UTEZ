# Git, GitHub y GitHub Pages

Práctica de control de versiones: crear un repositorio, trabajar con ramas, resolver un conflicto y publicar una página.

## Objetivo

Objetivo inferido de los comandos.

| Requisito | Estado |
|---|---|
| Crear un repositorio y conectarlo con GitHub | Cumple |
| Hacer commits con mensajes claros | Cumple parcialmente |
| Crear dos ramas y combinarlas | Cumple |
| Resolver un conflicto | Cumple |
| Publicar una página con GitHub Pages | No verificado |

## Cómo funciona

### 1. Crear el repositorio

```bash
git init
git config --local user.name "tu-usuario"
git config --local user.email "tu-correo@example.com"
git remote add origin https://github.com/tu-usuario/tu-repositorio.git
git checkout -b main
git add .
git commit -m "[ADD] Primer commit"
git push -u origin main
```

`--local` guarda los datos solo para ese repositorio. `-u` relaciona la rama con la del servidor; después basta `git push`.

### 2. Trabajar con ramas

Dos ramas cambiaron el mismo archivo. La primera se integró sin problemas. La segunda produjo un conflicto porque las dos modificaron la misma línea:

```mermaid
gitGraph
    commit id: "Inicio"
    commit id: "Nueva frase"
    branch rama1
    branch rama2
    checkout rama1
    commit id: "Frase de rama1"
    checkout rama2
    commit id: "Frase de rama2"
    checkout main
    merge rama1
    checkout rama2
    merge main id: "Conflicto resuelto"
    checkout main
    merge rama2
```

| Paso | Comando |
|---|---|
| Crear una rama y entrar en ella | `git checkout -b rama1` |
| Subirla | `git push -u origin rama1` |
| Volver a la principal | `git checkout main` |
| Traer los cambios de la rama | `git merge rama1` |

### 3. Resolver el conflicto

Git marca las dos versiones dentro del archivo:

```text
<<<<<<< HEAD
Hola desde rama2
=======
Hola desde rama1
>>>>>>> main
```

Se edita el archivo para dejar el resultado correcto y se borran las marcas. En la práctica se conservaron las dos frases. Después:

```bash
git add README.md
git commit -m "[MERGE] Se resolvieron conflictos"
```

### 4. Publicar la página

La [página](pagina/index.html) reúne ejemplos de Bootstrap: botones, tarjetas, formulario, pestañas, tabla y lista.

![Página con botones, tarjetas, formulario, tabla y perfil](imagenes/01-pagina-publicada.webp)

Para publicarla:

1. Sube `index.html` a la rama `main`.
2. En el repositorio, abre **Settings › Pages**.
3. En **Branch**, elige `main` y la carpeta `/ (root)`. Guarda.
4. En unos minutos queda en `https://tu-usuario.github.io/tu-repositorio/`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El control de versiones se practicó completo. La página ya no está publicada, así que ese paso no se pudo comprobar.
**Comprobado con:** la secuencia de comandos y sus respuestas, y la página en 390 y 1200 px de ancho.

### Lo que está bien

- Practica un conflicto real y lo resuelve sin perder cambios.
- Revisa el estado con `git status` y `git log` entre un paso y otro.
- Primero integra `main` en la rama y resuelve ahí el conflicto. Así la rama principal nunca queda a medias.

### Errores y cómo corregirlos

> **Un commit no tiene descripción.**
> **Por qué está mal:** su mensaje es `[]`. Al revisar el historial no se sabe qué cambió.
> **Cómo mejorarlo:** si todavía no se ha subido, el mensaje se corrige así:
>
> ```bash
> git commit --amend -m "[ADD] Se agrego el nombre"
> ```

> **`git add *` no incluye todos los cambios.**
> **Por qué está mal:** el asterisco solo toma los archivos visibles que existen. Deja fuera los ocultos, como `.gitignore`, y los que se borraron.
> **Cómo mejorarlo:** usar `git add .` y revisar con `git status` antes del commit.

> **La página no se adapta al teléfono.** [index.html](pagina/index.html#L22), líneas 22, 37, 58 y 98.
> **Por qué está mal:** `col-4` y `col-5` conservan la misma proporción en todas las pantallas. En 390 px, la tarjeta mide un tercio del ancho y el texto queda en una columna muy angosta.
> **Cómo mejorarlo:** ocupar todo el ancho en pantallas pequeñas y reemplazar el margen fijo `ms-5` por un contenedor.
>
> ```html
> <main class="container">
>   <div class="mt-5 col-12 col-md-6 col-lg-4">…</div>
> </main>
> ```

### Mejoras opcionales

- `git switch` hace lo mismo que `git checkout` al cambiar de rama, y no se confunde con restaurar archivos.
- El aviso `LF will be replaced by CRLF` no es un error. Git adapta los saltos de línea a Windows.

## Conceptos para repasar

- [Git y GitHub](../../Guia%20de%20estudio%20-%20Teoria.md#12-git-y-github)
- [Guía de Git y GitHub](../../../../../03-3er-cuatrimestre/Integradora-I/Proyecto-integrador/Guia%20de%20Git%20y%20GitHub.md) de tercer cuatrimestre

[Volver a los trabajos](../README.md)
