import { View, Text, TouchableOpacity, StyleSheet, SafeAreaView, ScrollView, Image, TextInput } from "react-native";
import { useContext } from "react";
import { AuthContext } from "../../context/AuthContext";
import { useTheme } from "../../context/ThemeContext";


const ClienteAjustesScreen = () => {
  const { logout } = useContext(AuthContext);
  const { theme, toggleTheme } = useTheme(); // Funcion para cambiar de tema

  return (
    <SafeAreaView>
      <ScrollView style={{ padding: 20, backgroundColor: theme.background, height: "100%" }}>
        <View style={styles.container}>
          <Text style={[styles.title, { color: theme.textColor, marginBottom: 30 }]}>✨ Ajustes ✨</Text>
          
          <TouchableOpacity
            style={styles.boton}
            onPress={toggleTheme}
          >
            <Text style={{ color: 'white', width: "100%", textAlign: "center", fontSize: 15 }}>Cambiar tema oscuro/claro</Text>
          </TouchableOpacity>

          <TouchableOpacity
            style={[styles.boton, { backgroundColor: "red" }]}
            onPress={logout}
          >
            <Text style={{ color: 'white', width: "100%", textAlign: "center", fontSize: 15 }}>Cerra sesion</Text>
          </TouchableOpacity>

        </View>


      </ScrollView>
    </SafeAreaView>
  );
};

const styles = StyleSheet.create({
  container: { flex: 1, justifyContent: 'center', alignItems: 'center' },
  title: { fontSize: 24, fontWeight: 'bold', marginBottom: "10px" },
  subtitle: { fontSize: 24, fontWeight: 'bold', marginBottom: "10px", paddingTop: "20px", width: "100%", textAlign: "center" },
  datoEtiqueta: { fontSize: 20, marginBottom: "30px", width: "100%", textAlign: "left" },
  etiqueta: { fontSize: 20, marginBottom: "5px", marginTop: 20, fontWeight: 'bold', width: "100%" },
  form: { marginHorizontal: 20, marginTop: 50 },
  boton: { marginHorizontal: 10, marginTop: 10, backgroundColor: "#2e91ed", padding: 10, borderRadius: 5, color: "white" },
  checkbox: { alignSelf: 'center' }
});

export default ClienteAjustesScreen;