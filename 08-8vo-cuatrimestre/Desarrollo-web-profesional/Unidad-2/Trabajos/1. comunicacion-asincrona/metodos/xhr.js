// XMLHttpRequest: la forma más antigua. Aquí se envuelve en una promesa para usarla igual que las demás.
function pedir(metodo, url, cuerpo) {
  return new Promise((resolver, rechazar) => {
    const xhr = new XMLHttpRequest();
    xhr.open(metodo, url);
    xhr.setRequestHeader('Content-Type', 'application/json');

    // Se ejecuta cuando hay respuesta, aunque sea un error del servidor
    xhr.onload = () => {
      const datos = xhr.responseText ? JSON.parse(xhr.responseText) : null;
      if (xhr.status >= 200 && xhr.status < 300) resolver(datos);
      else rechazar(new Error(datos?.error ?? `Error ${xhr.status}`));
    };
    // Se ejecuta cuando no hubo respuesta
    xhr.onerror = () => rechazar(new Error('No hay conexión con el servidor'));

    xhr.send(cuerpo ? JSON.stringify(cuerpo) : null);
  });
}

export const listar = () => pedir('GET', '/api/tareas');
export const crear = (titulo) => pedir('POST', '/api/tareas', { titulo });
export const actualizar = (id, titulo) => pedir('PUT', `/api/tareas/${id}`, { titulo });
export const borrar = (id) => pedir('DELETE', `/api/tareas/${id}`);
