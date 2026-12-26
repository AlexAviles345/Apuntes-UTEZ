import { Alert, FlatList, View, Text, TouchableOpacity, StyleSheet, SafeAreaView, ScrollView, Image, TextInput } from "react-native";
import { useContext, useState, useEffect } from "react";
import { AuthContext } from "../../context/AuthContext";
import { useTheme } from "../../context/ThemeContext";
import { useCompras } from "../../context/ComprasContext";

import axios from "axios";


const ClienteDetallesProductoScreen = ({ route }) => {
  const { producto } = route.params;
  const { logout } = useContext(AuthContext);
  const { theme, toggleTheme } = useTheme(); // Funcion para cambiar de tema
  const { carrito, setCarrito } = useCompras();


  const [comentarios, setComentarios] = useState([]);

  useEffect(() => {
    const fetchData = async () => {
      // Se hace la consulta a la api
      try {
        const resp = await axios.get('https://jsonplaceholder.typicode.com/comments');
        setComentarios(resp.data);
      } catch (error) {
        console.error('Error cargando comentarios:', error);
      } finally {
        setLoading(false);
      }
    };

    fetchData();
  }, []);

  const agregarCarrito = (item) => {
    Alert.alert(
      "Carrito",
      "¿Está seguro que desea agregar el producto al carrito?",
      [
        {
          text: "Si", onPress: () => {
            if (carrito.find((producto) => producto.id === item.id)) {
              Alert.alert("Error", "El producto ya se encuentra en el carrito");
            } else {

              Alert.alert("Éxito", "Producto agregado al carrito correctamente");
              setCarrito((carrito) => [...carrito, item]);
              console.log(carrito);
            }
          }
        },
        {
          text: "No", onPress: () => { }, style: 'cancel'
        }
      ]
    )
  }

  return (
    <SafeAreaView>
      <ScrollView style={[{ padding: 20 }, { backgroundColor: theme.background }]}>
        <View style={[styles.container, { paddingBottom: 50 }]}>
          <Text style={[styles.title, { color: theme.textColor }]}>✨ {producto.title} ✨</Text>
          <View style={{ width: "100%", flexDirection: "row", justifyContent: "center", marginBottom: 20 }}>
            <Image
              source={{ uri: producto.image }}
              style={{ width: 200, height: 200 }}
              borderRadius={20}
            />
          </View>

          <View style={styles.form}>
            <Text style={[styles.etiqueta, { color: theme.textColor }]}>
              Precio: <Text style={styles.datoEtiqueta}>${producto.price}</Text>
            </Text>

            <Text style={[styles.etiqueta, { color: theme.textColor }]}>
              Categoria: <Text style={styles.datoEtiqueta}>{producto.category}</Text>
            </Text>

            <Text style={[styles.etiqueta, { color: theme.textColor }]}>
              Descripción: <Text style={styles.datoEtiqueta}>{producto.description}</Text>
            </Text>
          </View>

          <TouchableOpacity
            style={[styles.boton, { backgroundColor: "#2e91ed" }]}
            onPress={() => agregarCarrito(producto)}
          >
            <Text style={{ color: 'white', fontSize: 15 }}>Agregar al carrito</Text>
          </TouchableOpacity>

          <TouchableOpacity
            style={[styles.boton, { backgroundColor: "red" }]}
          >
            <Text style={{ color: 'white', fontSize: 15 }}>Eliminar de carrito</Text>
          </TouchableOpacity>



          <Text style={[styles.title, { marginTop: 60, color: theme.textColor }]}>Comentarios</Text>
          <FlatList
            style={{ marginBottom: 40 }}
            data={comentarios}
            keyExtractor={(item) => item.id}
            renderItem={({ item, index }) => (
              <TouchableOpacity
                style={[styles.card, { backgroundColor: theme.backgroundCard }]}
              >
                <Text style={[styles.nombrePlatillo, { color: theme.textColor }]}>
                  {item.email}
                </Text>
                <Text style={[styles.text, { color: theme.textColor }]}>{item.body}</Text>

              </TouchableOpacity>
            )}
          />


        </View>


      </ScrollView>
    </SafeAreaView>
  );
};

const styles = StyleSheet.create({
  container: { flex: 1, justifyContent: 'center', alignItems: 'center' },
  title: { fontSize: 24, fontWeight: 'bold', marginBottom: "10px" },
  subtitle: { fontSize: 24, fontWeight: 'bold', marginBottom: "10px", paddingTop: "20px", width: "100%", textAlign: "center" },
  etiqueta: {
    fontSize: 20,
    fontWeight: 'bold',
    marginBottom: "5px",
    marginTop: 20,
    marginLeft: 15

  },
  datoEtiqueta: {
    paddingRight: 15,
    fontWeight: 'normal', // Sobrescribe el bold de etiqueta
    color: '#00000'         // Añade un color diferente
  },
  form: { width: "100%", marginHorizontal: 20, flex: 1, justifyContent: 'flex-start' },
  boton: { marginHorizontal: 10, marginTop: 10, padding: 10, borderRadius: 5 },
  checkbox: { alignSelf: 'center' },
  card: {
    margin: 10,
    padding: 20,
    borderRadius: 10,
    backgroundColor: "#fff",
    shadowColor: "#000",
    shadowOpacity: 0.1,
    shadowRadius: 4,
    elevation: 3,
  },
  sectionTitle: {
    width: "85%",
    marginHorizontal: 20,
    marginVertical: 20,
    fontSize: 25,
    fontWeight: 'bold',
    textAlign: "center",
  },
  header: {
    flexDirection: "row",
    alignItems: "center",
    marginBottom: 10,
  },
  avatar: {
    width: 40,
    height: 40,
    borderRadius: 20,
    marginRight: 10,
  },
  userInfo: {
    flex: 1,
  },
  nombrePlatillo: {
    fontWeight: "bold",
    fontSize: 16,
  },
  time: {
    color: "gray",
    fontSize: 12,
  },
  text: {
    fontSize: 14,
    marginBottom: 10,
    marginTop: 10,
  },
});

export default ClienteDetallesProductoScreen;