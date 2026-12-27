// Axios convierte a JSON solo y rechaza los errores del servidor.
const api = window.axios.create({ baseURL: '/api', timeout: 5000 });

// Un interceptor atiende todas las respuestas en un solo lugar
api.interceptors.response.use(
  (respuesta) => respuesta.data || null,
  (error) => Promise.reject(new Error(error.response?.data?.error ?? 'No hay conexión con el servidor')),
);

export const listar = () => api.get('/tareas');
export const crear = (titulo) => api.post('/tareas', { titulo });
export const actualizar = (id, titulo) => api.put(`/tareas/${id}`, { titulo });
export const borrar = (id) => api.delete(`/tareas/${id}`);
