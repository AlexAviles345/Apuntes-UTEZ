# Guía de Git y GitHub para trabajar en equipo

Cómo trabajan varias personas en el mismo proyecto sin borrar el avance de las demás: cada una en su rama, y los cambios entran a la rama principal con una revisión.

Cada paso se puede hacer con **GitHub Desktop** o con la **terminal**. Ambos usan el mismo Git, así que se pueden combinar.

## Tabla de Contenidos

1. [Palabras que hay que conocer](#1-palabras-que-hay-que-conocer)
2. [Preparar la computadora](#2-preparar-la-computadora)
3. [Clonar el proyecto y entrar a tu rama](#3-clonar-el-proyecto-y-entrar-a-tu-rama)
4. [Guardar y subir cambios](#4-guardar-y-subir-cambios)
5. [Pedir que los cambios entren al proyecto](#5-pedir-que-los-cambios-entren-al-proyecto)
6. [Actualizar tu rama](#6-actualizar-tu-rama)
7. [Resolver un conflicto](#7-resolver-un-conflicto)
8. [Borrar archivos y deshacer](#8-borrar-archivos-y-deshacer)
9. [Qué no se sube](#9-qué-no-se-sube)
10. [Preguntas de repaso](#10-preguntas-de-repaso)
11. [Para profundizar](#11-para-profundizar)

## 1. Palabras que hay que conocer

| Palabra | Qué es |
|---|---|
| **Git** | Programa que guarda el historial de los archivos en tu computadora |
| **GitHub** | Sitio que guarda una copia en internet para compartirla |
| **Repositorio** | La carpeta del proyecto con todo su historial |
| **Commit** | Un punto guardado del proyecto, con un mensaje que dice qué cambió |
| **Rama** | Una línea de trabajo separada. La principal se llama `main` |
| **`origin`** | El nombre que Git le da a la copia de GitHub |
| **Pull request** | Solicitud para unir una rama con otra. Permite revisar antes |

```mermaid
gitGraph
    commit id: "inicio"
    branch rama-ana
    commit id: "formulario"
    checkout main
    branch rama-luis
    commit id: "base de datos"
    checkout main
    merge rama-ana tag: "pull request"
    checkout rama-luis
    merge main id: "se actualiza"
    commit id: "consultas"
    checkout main
    merge rama-luis tag: "pull request "
```

## 2. Preparar la computadora

1. Instala [Git](https://git-scm.com/downloads) y [GitHub Desktop](https://desktop.github.com/).
2. Inicia sesión en GitHub Desktop con tu cuenta.
3. Abre **Git Bash** y di quién eres. Estos datos aparecen en cada commit.

```bash
git config --global user.name "Tu Nombre"
git config --global user.email "tu_correo@example.com"
git config --global --list
```

El último comando muestra lo que quedó guardado.

> El correo del commit es **público** si el repositorio es público. Para ocultarlo, usa la dirección `noreply` que da GitHub en *Settings → Emails*.

## 3. Clonar el proyecto y entrar a tu rama

Clonar descarga el repositorio completo, con su historial.

| GitHub Desktop | Terminal |
|---|---|
| *File → Clone repository*, elige el proyecto y la carpeta | `git clone https://github.com/usuario/proyecto.git` |
| *Current branch*, elige tu rama | `git switch mi-rama` |
| *Current branch → New branch*, para crear una | `git switch -c mi-rama` |

Después abre esa carpeta en IntelliJ con *File → Open*.

**Antes de escribir código, revisa en qué rama estás.** GitHub Desktop la muestra arriba, en *Current branch*. En la terminal:

```bash
git status
```

Si trabajaste en `main` por error y todavía no hiciste commit, no pasa nada: crea o cambia de rama y los cambios se van contigo.

## 4. Guardar y subir cambios

```mermaid
flowchart LR
    A[Archivos<br/>modificados] -->|git add| B[Preparados]
    B -->|git commit| C[Historial en<br/>tu computadora]
    C -->|git push| D[GitHub]
```

Un **commit** solo guarda en tu computadora. Hasta hacer **push** nadie más lo ve.

| Paso | GitHub Desktop | Terminal |
|---|---|---|
| Ver qué cambió | Pestaña *Changes* | `git status` y `git diff` |
| Elegir archivos | Casillas de cada archivo | `git add ruta/del/archivo` |
| Guardar | Título, descripción y *Commit to mi-rama* | `git commit -m "Agrega el formulario de reservas"` |
| Subir | *Push origin* | `git push` |

La primera vez que subes una rama nueva hay que indicar a dónde va:

```bash
git push -u origin mi-rama
```

En GitHub Desktop, el verde marca los archivos nuevos, el amarillo los modificados y el rojo los eliminados.

**Buenos mensajes:** el título dice qué hace el cambio en una línea. La descripción explica el porqué.

| Poco útil | Útil |
|---|---|
| `cambios` | `Valida que el correo no esté registrado` |
| `ya quedó` | `Corrige la hora de las reservas canceladas` |

Es mejor hacer varios commits pequeños que uno con todo. Si algo falla, se encuentra más rápido.

## 5. Pedir que los cambios entren al proyecto

Tus cambios están en tu rama, pero todavía no en `main`. Para unirlos se abre un **pull request**.

1. En GitHub Desktop, presiona *Create Pull Request*. Se abre la página de GitHub.
2. Revisa que diga `base: main` y `compare: mi-rama`.
3. Escribe un título y qué se agregó, y presiona *Create pull request*.
4. Otra persona revisa el código. Puede comentar o pedir cambios.
5. Si pide cambios, corrige en la misma rama y haz push. El pull request se actualiza solo.
6. Cuando está aprobado, se presiona *Merge pull request*.

Revisar antes de unir evita que una función nueva rompa las que ya servían. En *Settings → Branches* se puede **proteger `main`** para que nadie suba cambios sin pasar por aquí.

## 6. Actualizar tu rama

Mientras trabajas, `main` sigue avanzando. Actualiza tu rama **antes de empezar cada día** y antes de abrir un pull request.

**GitHub Desktop**

1. Confirma que estás en tu rama.
2. *Current branch → Choose a branch to merge into mi-rama*.
3. Elige `main` y presiona *Create a merge commit*.
4. Presiona *Push origin*.

**Terminal**

```bash
git fetch origin
git merge origin/main
git push
```

`git fetch` descarga lo nuevo sin tocar tus archivos. `git merge` lo une con tu rama.

> Haz commit de tus cambios antes de actualizar. Si no, Git puede rechazar la unión para no sobrescribirlos.

## 7. Resolver un conflicto

Hay un **conflicto** cuando dos personas cambiaron las mismas líneas. Git no puede elegir y marca el archivo:

```text
<<<<<<< HEAD
<h1>Reserva tu cancha</h1>
=======
<h1>Nueva reserva</h1>
>>>>>>> origin/main
```

- Entre `<<<<<<<` y `=======` está tu versión.
- Entre `=======` y `>>>>>>>` está la que viene de `main`.

Para resolverlo:

1. Decide con la otra persona qué versión se queda, o combina ambas.
2. Borra las tres líneas con marcas.
3. Comprueba que el proyecto funcione.
4. Guarda la unión:

```bash
git add ruta/del/archivo
git commit
```

Si te equivocas a la mitad, `git merge --abort` regresa todo a como estaba antes de unir.

## 8. Borrar archivos y deshacer

Si borras un archivo que ya estaba en GitHub, **ese borrado también es un cambio**. Se elimina de la nube al hacer commit y push, igual que cualquier otro.

```bash
git rm ruta/del/archivo
git commit -m "Elimina la vista que ya no se usa"
git push
```

Antes de borrar algo que otros usan, avisa. El archivo sigue en el historial, así que se puede recuperar.

| Quiero | Comando |
|---|---|
| Descartar lo que cambié en un archivo, sin commit | `git restore archivo` |
| Quitar un archivo de los preparados | `git restore --staged archivo` |
| Corregir el mensaje del último commit, sin push | `git commit --amend` |
| Deshacer un commit que ya subí | `git revert <id-del-commit>` |

`git revert` crea un commit nuevo que hace lo contrario. No borra el historial, y por eso es seguro en una rama compartida. `git restore archivo` sí pierde lo que no guardaste.

## 9. Qué no se sube

El archivo **`.gitignore`** lista lo que Git debe ignorar:

```gitignore
# Se genera al compilar
target/

# Configuración personal del editor
.idea/

# Contraseñas y claves
db_connection.properties
.env
```

- Solo funciona con archivos que Git **todavía no sigue**. Si ya se subió, primero se quita con `git rm --cached archivo`.
- En lugar del archivo con datos reales se sube un ejemplo, como `db_connection.properties.example`.
- Una regla muy amplia causa problemas. `*.xml` también ignora `pom.xml`, y sin él Maven no puede compilar.

> **Si subes una contraseña, cámbiala.** Borrar el archivo no la quita del historial, y cualquiera puede leer los commits anteriores.

## 10. Preguntas de repaso

<details>
<summary>1. ¿Qué diferencia hay entre commit y push?</summary>

Commit guarda los cambios en tu computadora. Push los envía a GitHub.

</details>

<details>
<summary>2. ¿Por qué no se trabaja directamente en <code>main</code>?</summary>

Porque es la versión que todos usan. Un error ahí afecta a todo el equipo. En una rama se puede probar y revisar antes de unir.

</details>

<details>
<summary>3. ¿Qué hace un pull request?</summary>

Pide unir una rama con otra y muestra los cambios para que alguien los revise antes.

</details>

<details>
<summary>4. ¿Por qué aparece un conflicto?</summary>

Porque dos ramas cambiaron las mismas líneas de un archivo y Git no puede saber cuál es la correcta.

</details>

<details>
<summary>5. Borraste un archivo y sigue en GitHub. ¿Qué faltó?</summary>

Hacer commit del borrado y push.

</details>

<details>
<summary>6. Agregaste <code>.env</code> a <code>.gitignore</code>, pero Git lo sigue subiendo. ¿Por qué?</summary>

Porque ya estaba en el repositorio. Hay que ejecutar `git rm --cached .env`, hacer commit y cambiar las contraseñas que tenía.

</details>

## 11. Para profundizar

- [Pro Git en español](https://git-scm.com/book/es/v2), libro gratuito
- [Documentación de GitHub Desktop](https://docs.github.com/es/desktop)
- [Acerca de los pull requests](https://docs.github.com/es/pull-requests/collaborating-with-pull-requests/proposing-changes-to-your-work-with-pull-requests/about-pull-requests)

[Volver a la materia](README.md)
