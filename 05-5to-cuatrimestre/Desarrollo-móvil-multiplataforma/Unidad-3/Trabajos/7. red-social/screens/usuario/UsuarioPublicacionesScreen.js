import { View, Text, ActivityIndicator, TouchableOpacity, StyleSheet, SafeAreaView, ScrollView, FlatList, Image } from "react-native";
import { useContext, useEffect, useState } from "react";
import { AuthContext } from "../../context/AuthContext";
import { useTheme } from "../../context/ThemeContext";

import api from './../../src/config/api';

const publicaciones = [
    { persona: "Roberto", fecha: "11-03-2025", comentario: "Hola amikos, como están?", imgPerfil: require("./../../assets/fotoGato.webp"), publicacion: require("./../../assets/meme.webp") },
    { persona: "Juan", fecha: "12-03-2025", comentario: "Hola quiero funar a esta persona, le dio laik a mi foto de perfil y no me cai bien", imgPerfil: require("./../../assets/fotoGato2.webp"), publicacion: require("./../../assets/fotoGatoUnU.webp") }
]

const UsuarioPublicacionesScreen = ({ navigation }) => {
    const { logout } = useContext(AuthContext);
    const { theme, toggleTheme } = useTheme(); // Funcion para cambiar de tema

    return (
        <SafeAreaView style={{ backgroundColor: theme.background }}>
            <ScrollView style={{ padding: 20 }}>

                <View style={styles.container}>

                    <FlatList
                        data={publicaciones}
                        keyExtractor={(item, index) => index.toString()}
                        renderItem={({ item, index }) => (

                            <View style={[styles.card, { backgroundColor: theme.backgroundCard }]}>
                                <View style={styles.header}>
                                    <Image source={item.imgPerfil} style={styles.avatar} />
                                    <View style={styles.userInfo}>
                                        <Text style={[styles.userName, { color: theme.textColor }]}>{item.persona}</Text>
                                        <Text style={[styles.time, { color: theme.textColor }]}>{item.fecha}</Text>
                                    </View>
                                </View>
                                <Text style={[styles.text, { color: theme.textColor }]}>{item.comentario}</Text>
                                <Image source={item.publicacion} style={styles.image} />
                                <View style={styles.actions}>
                                    <TouchableOpacity style={styles.button}><Text>👍</Text></TouchableOpacity>
                                    <TouchableOpacity style={styles.button}><Text>💬</Text></TouchableOpacity>
                                    <TouchableOpacity style={styles.button}><Text>🔗</Text></TouchableOpacity>
                                </View>
                            </View>

                        )}
                    />


                </View>

            </ScrollView>
        </SafeAreaView>
    );
};

const styles = StyleSheet.create({
    container: { flex: 1 },
    card: {
        margin: 10,
        padding: 10,
        borderRadius: 10,
        backgroundColor: "#fff",
        shadowColor: "#000",
        shadowOpacity: 0.1,
        shadowRadius: 4,
        elevation: 3,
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
    userName: {
        fontWeight: "bold",
    },
    time: {
        color: "gray",
        fontSize: 12,
    },
    text: {
        fontSize: 14,
        marginBottom: 10,
    },
    image: {
        width: "100%",
        height: 200,
        borderRadius: 10,
        marginBottom: 10,
    },
    actions: {
        flexDirection: "row",
        justifyContent: "space-around",
    },
    button: {
        padding: 10,
    },
});

export default UsuarioPublicacionesScreen;
