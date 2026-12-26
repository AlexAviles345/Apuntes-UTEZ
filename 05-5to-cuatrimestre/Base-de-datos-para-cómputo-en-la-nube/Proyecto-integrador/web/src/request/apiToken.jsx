// apiToken.js
import axios from 'axios';
import { getToken } from './../storage/AuthService';

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL;

const apiToken = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    "Content-Type": "application/json"
  },
});

apiToken.interceptors.request.use(
  (config) => {
    const token = getToken();
    
    if (token) {
      // Verificar si el token ya incluye "Bearer" o no
      if (token.startsWith("Bearer ")) {
        config.headers.Authorization = token;
      } else {
        config.headers.Authorization = `Bearer ${token}`;
      }
    }
    
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

// Añadir interceptor para respuestas
apiToken.interceptors.response.use(
  (response) => {
    return response;
  },
  (error) => {
    return Promise.reject(error);
  }
);

export default apiToken;