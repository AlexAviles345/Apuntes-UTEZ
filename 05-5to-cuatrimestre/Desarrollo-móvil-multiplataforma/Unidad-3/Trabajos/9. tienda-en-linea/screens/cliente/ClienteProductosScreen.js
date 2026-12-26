import { View, Text, ActivityIndicator, TouchableOpacity, StyleSheet, SafeAreaView, ScrollView, FlatList, Image } from "react-native";
import { useContext, useEffect, useState } from "react";
import { AuthContext } from "../../context/AuthContext";
import { useTheme } from "../../context/ThemeContext";
import { useCompras } from "../../context/ComprasContext";


import api from '../../src/config/api';


const UsuarioPromocionesSreen = ({ navigation }) => {
    const { logout } = useContext(AuthContext);
    const { theme, toggleTheme } = useTheme(); // Funcion para cambiar de tema
    const { compras, setCompras, carrito, setCarrito } = useCompras();

    const [productos, setProductos] = useState([]);
    const [loading, setLoading] = useState(false);

    useEffect(() => {
        const fetchData = async () => {
            // Se hace la consulta a la api
            try {
                const resp = await api.get('/products');
                setProductos(resp.data);
            } catch (error) {
                console.error('Error cargando productos:', error);
            } finally {
                setLoading(false);
            }
        };

        fetchData();
    }, []);

    return (
        <SafeAreaView style={{ backgroundColor: theme.background, alignContent: "center" }}>

            <ScrollView style={{ padding: 20 }}>

                <Text style={[styles.sectionTitle, { color: theme.textColor }]}>Productos</Text>

                {loading ? (
                    <ActivityIndicator size="large" color="#FF5733" />
                ) : (


                    <View style={styles.container}>

                        <FlatList
                            style={{ marginBottom: 40 }}
                            data={productos}
                            keyExtractor={(item) => item.id}
                            renderItem={({ item, index }) => (
                                <TouchableOpacity
                                    style={[styles.card, { backgroundColor: theme.backgroundCard }]}
                                    onPress={() => navigation.navigate("Detalles", { producto: item })}
                                >
                                    <View style={styles.cardTitle}>
                                        <Text style={[styles.nombrePlatillo, { color: theme.textColor }]}>
                                            {item.title}
                                        </Text>
                                    </View>
                                    <Image source={{ uri: item.image }} style={styles.image} />
                                    <View style={styles.detailsContainer}>
                                        <Text style={[styles.text, { color: theme.textColor }]}>Precio: ${item.price}</Text>
                                    </View>
                                </TouchableOpacity>
                            )}
                        />


                    </View>


                )}

            </ScrollView>

        </SafeAreaView>
    );
};

const styles = StyleSheet.create({
    container: { flex: 1 },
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
        width: "100%",
        textAlign: "center",
        fontSize: 14,
        marginBottom: 10,
    },
    image: {
        width: "100%",
        height: 200,
        borderRadius: 10,
        marginBottom: 10,
    },
    cardTitle: {
        flexDirection: "row",
        justifyContent: "space-around",
        marginBottom: 10,
    },
    button: {
        padding: 10,
    },
});

export default UsuarioPromocionesSreen;
