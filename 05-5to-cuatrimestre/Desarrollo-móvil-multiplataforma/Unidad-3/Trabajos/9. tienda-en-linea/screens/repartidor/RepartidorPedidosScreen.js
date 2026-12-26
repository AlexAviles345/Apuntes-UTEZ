import { View, Text, ActivityIndicator, TouchableOpacity, StyleSheet, SafeAreaView, ScrollView, FlatList, Image } from "react-native";
import { useContext, useEffect, useState } from "react";
import { AuthContext } from "../../context/AuthContext";
import { useTheme } from "../../context/ThemeContext";
import { useCompras } from "../../context/ComprasContext";
import { RadioButton } from 'react-native-paper'; // Importa RadioButton

import api from './../../src/config/api';

const CocteleroCoctelesScreen = ({ navigation }) => {
    const { logout } = useContext(AuthContext);
    const { theme, toggleTheme } = useTheme(); // Funcion para cambiar de tema
    const { compras, setCompras, carrito, setCarrito } = useCompras();

    const [estadoPedido, setEstadoPedido] = useState('En camino'); // Estado para los radio buttons

    const [ofertas, setOfertas] = useState([]);
    const [load, setLoad] = useState(false);

    useEffect(() => {
        console.log("compras: ", compras);
    }, []);

    return (
        <SafeAreaView style={{ backgroundColor: theme.background, alignContent: "center", height: "100%" }}>

            <ScrollView style={{ padding: 20 }}>

                <Text style={[styles.sectionTitle, { color: theme.textColor }]}>Pedidos</Text>

                <Text style={[styles.pedido, { color: theme.textColor }]}>
                    Pedidos
                </Text>
                
                {load ? (
                    <ActivityIndicator size="large" color="#FF5733" />
                ) : (
                    <View style={styles.container}>
                        <FlatList
                            style={{ marginBottom: 10, }}
                            data={compras}
                            keyExtractor={(item, index) => index.toString()} // Convertir a string para evitar advertencias
                            renderItem={({ item, index }) => (
                                <TouchableOpacity
                                    style={[styles.card, { backgroundColor: theme.backgroundCard }]}
                                    onPress={() => navigation.navigate('Detalles', { productos: item })}
                                >
                                    <Text style={[styles.pedido, { color: theme.textColor }]}>
                                        Pedido {index + 1}
                                    </Text>
                                    {item.map((producto, index) => (
                                        <Text key={index} style={[styles.text, { color: theme.textColor }]}>
                                            - {producto.title}
                                        </Text>
                                    ))}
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
    pedido: {
        fontWeight: "bold",
        fontSize: 16,
    },
    text: {
        fontSize: 14,
        marginBottom: 10,
        marginTop: 10,
    },
});

export default CocteleroCoctelesScreen;