// fetch con async/await: hace lo mismo que .then(), pero se lee de arriba abajo.
async function pedir(metodo, url, cuerpo) {
  const respuesta = await fetch(url, {
    method: metodo,
    headers: { 'Content-Type': 'application/json' },
    body: cuerpo ? JSON.stringify(cuerpo) : undefined,
    signal: AbortSignal.timeout(5000), // se cancela a los 5 segundos
  });

  const texto = await respuesta.text(); // un 204 no trae cuerpo
  const datos = texto ? JSON.parse(texto) : null;

  if (!respuesta.ok) throw new Error(datos?.error ?? `Error ${respuesta.status}`);
  return datos;
}

export const listar = () => pedir('GET', '/api/tareas');
export const crear = (titulo) => pedir('POST', '/api/tareas', { titulo });
export const actualizar = (id, titulo) => pedir('PUT', `/api/tareas/${id}`, { titulo });
export const borrar = (id) => pedir('DELETE', `/api/tareas/${id}`);
