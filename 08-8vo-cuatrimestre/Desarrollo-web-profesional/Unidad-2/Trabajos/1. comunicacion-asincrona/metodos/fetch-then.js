// fetch con .then(): cada paso devuelve una promesa que recibe el siguiente.
function pedir(metodo, url, cuerpo) {
  return fetch(url, {
    method: metodo,
    headers: { 'Content-Type': 'application/json' },
    body: cuerpo ? JSON.stringify(cuerpo) : undefined,
  })
    .then((respuesta) => respuesta.text().then((texto) => ({ respuesta, datos: texto ? JSON.parse(texto) : null })))
    .then(({ respuesta, datos }) => {
      // fetch no falla con 400 ni 500: hay que revisar "ok"
      if (!respuesta.ok) throw new Error(datos?.error ?? `Error ${respuesta.status}`);
      return datos;
    });
}

export const listar = () => pedir('GET', '/api/tareas');
export const crear = (titulo) => pedir('POST', '/api/tareas', { titulo });
export const actualizar = (id, titulo) => pedir('PUT', `/api/tareas/${id}`, { titulo });
export const borrar = (id) => pedir('DELETE', `/api/tareas/${id}`);
