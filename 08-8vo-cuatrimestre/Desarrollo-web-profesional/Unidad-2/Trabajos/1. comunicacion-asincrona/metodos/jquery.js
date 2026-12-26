// $.ajax de jQuery. Sí rechaza cuando el servidor responde con un error.
async function pedir(metodo, url, cuerpo) {
  try {
    const datos = await window.$.ajax({
      url,
      method: metodo,
      contentType: 'application/json',
      data: cuerpo ? JSON.stringify(cuerpo) : undefined, // jQuery no convierte a JSON por su cuenta
    });
    return datos ?? null;
  } catch (xhr) {
    throw new Error(xhr.responseJSON?.error ?? 'No hay conexión con el servidor');
  }
}

export const listar = () => pedir('GET', '/api/tareas');
export const crear = (titulo) => pedir('POST', '/api/tareas', { titulo });
export const actualizar = (id, titulo) => pedir('PUT', `/api/tareas/${id}`, { titulo });
export const borrar = (id) => pedir('DELETE', `/api/tareas/${id}`);
