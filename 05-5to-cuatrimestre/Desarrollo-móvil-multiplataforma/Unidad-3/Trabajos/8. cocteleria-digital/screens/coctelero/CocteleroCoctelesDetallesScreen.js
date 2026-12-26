import { View, Text, TouchableOpacity, StyleSheet, SafeAreaView, ScrollView, Image, TextInput } from "react-native";
import { useContext } from "react";
import { AuthContext } from "../../context/AuthContext";


const perfil = { user: "Alex Aviles", email: "alex@example.com" }

const CocteleroCoctelesDetallesScreen = ({ route }) => {
    const { comida } = route.params;
  const { logout } = useContext(AuthContext);

  return (
    <SafeAreaView>
      <ScrollView style={{ padding: 20 }}>
        <View style={styles.container}>
          <Text style={styles.title}>✨ { comida.strDrink } ✨</Text>
          <Image
            source={{ uri: comida.strDrinkThumb }}
            style={{ width: 200, height: 200, marginBottom: "20px", marginTop: "20px" }}
            borderRadius={20}
          />

          <Text style={styles.etiqueta}> Tipo bebida: { comida.strAlcoholic }</Text>

          <Text style={styles.etiqueta}> Categoria: {comida.strCategory}</Text>
      
          <Text style={styles.etiqueta}> Instrucciones:</Text>
          <Text style={styles.datoEtiqueta}>{comida.strInstructions}</Text>
         
          <Text style={styles.etiqueta}> Fecha modificacion: {comida. dateModified}</Text>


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

export default CocteleroCoctelesDetallesScreen;