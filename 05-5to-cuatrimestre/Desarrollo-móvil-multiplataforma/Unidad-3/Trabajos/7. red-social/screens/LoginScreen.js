import { useState, useContext, useEffect } from "react";
import { View, Text, TextInput, TouchableOpacity, StyleSheet } from "react-native";
import { AuthContext } from "../context/AuthContext";

import api from '../src/config/api';

const LoginScreen = () => {
  const { login } = useContext(AuthContext);
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");

  const iniciarSesion = () => {

  }

  // Consulta al endpoint de https://reqres.in/api/login
  useEffect(() => {
    const fetchPersonas = async () => {
      try {
        const response = await api.post('/api/login', {
          "email": "eve.holt@reqres.in",
          "password": "cityslicka"
        }, {
          headers: {
            'Content-Type': 'application/json'
          }
        });
        console.log( "token: ", response.data.token )

      } catch (error) {
        console.error('Error fetching token:', error);
      } finally {
        setLoading(false);
      }
    };

    fetchPersonas();
  }, []);

  return (
    <View style={styles.container}>
      <Text style={styles.title}>Bienvenido</Text>
      <TextInput
        style={styles.input}
        placeholder="Usuario"
        autoCapitalize="none"
        onChangeText={(text) => setUsername(text.trim().toLowerCase())}
      />
      <TextInput
        style={styles.input}
        placeholder="Contraseña"
        secureTextEntry
        autoCapitalize="none"
        onChangeText={setPassword}
      />
      <TouchableOpacity style={styles.button} onPress={() => login(username, password)}>
        <Text style={styles.buttonText}>Iniciar Sesión</Text>
      </TouchableOpacity>
    </View>
  );
};

const styles = StyleSheet.create({
  container: { flex: 1, justifyContent: "center", alignItems: "center", backgroundColor: "#4679d3" },
  title: { fontSize: 24, fontWeight: "bold", marginBottom: 20, color: "white" },
  input: { width: "80%", height: 40, borderWidth: 1, marginVertical: 10, padding: 8, backgroundColor: "#fff", borderRadius: 8 },
  button: { backgroundColor: "red", padding: 12, borderRadius: 8, marginTop: 10 },
  buttonText: { color: "white", fontSize: 16, fontWeight: "bold" },
});

export default LoginScreen;