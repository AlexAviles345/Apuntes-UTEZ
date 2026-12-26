import { View, Text, ActivityIndicator, TouchableOpacity, StyleSheet, SafeAreaView, ScrollView, FlatList, Image } from "react-native";
import { useContext, useEffect, useState } from "react";
import { AuthContext } from "../../context/AuthContext";
import { useTheme } from "../../context/ThemeContext";


import api from './../../src/config/api';

const publicaciones = [
    { persona: "Roberto", fecha: "11-03-2025", comentario: "Hola amikos, como están?" },
    { persona: "Juan", fecha: "12-03-2025", comentario: "Hola quiero funar a esta persona, le dio laik a mi foto de perfil y no me cai bien" }
]

const UsuarioPromocionesSreen = ({ navigation }) => {
    const { logout } = useContext(AuthContext);
    const { theme, toggleTheme } = useTheme(); // Funcion para cambiar de tema

    const [ofertas, setOfertas] = useState([]);
    const [load, setLoad] = useState(false);

    useEffect(() => {
        const fetchData = async () => {
            try {
                setLoad(true);
                let newOfertas = [];

                for (let i = 0; i < 8; i++) {
                    const resp = await api.get('/v1/1/random.php');
                    console.log(resp.data);
                    newOfertas.push(resp.data.drinks[0]); // Agregamos solo el primer cóctel
                }

                setOfertas(newOfertas); // Actualizamos el estado con los nuevos datos
            } catch (error) {
                console.log("Error al cargar datos: ", error);
            } finally {
                setLoad(false);
            }
        };

        fetchData();
    }, []);

    return (
        <SafeAreaView style={{ backgroundColor: theme.background, alignContent: "center" }}>

            <ScrollView style={{ padding: 20 }}>

                <Text style={styles.sectionTitle}>Promociones hoy</Text>

                {load ? (
                    <ActivityIndicator size="large" color="#FF5733" />
                ) : (


                    <View style={styles.container}>

                        <FlatList
                            style={{ marginBottom: 40 }}
                            data={ofertas}
                            keyExtractor={(item) => item.idDrink.toString()}
                            renderItem={({ item, index }) => (
                                <TouchableOpacity
                                    style={[styles.card, { backgroundColor: theme.backgroundCard }]}
                                    onPress={() => navigation.navigate("Detalles", { comida: item })}
                                >
                                    <View style={styles.cardTitle}>
                                        <Text style={[styles.nombrePlatillo, { color: theme.textColor }]}>
                                            {item.strDrink}
                                        </Text>
                                    </View>
                                    <Image source={{ uri: item.strDrinkThumb }} style={styles.image} />
                                    <View style={styles.detailsContainer}>
                                        <Text style={[styles.text, { color: theme.textColor }]}>Ver detalles</Text>
                                        <Text style={[styles.discount, { color: "red" }]}>20% de descuento</Text>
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
