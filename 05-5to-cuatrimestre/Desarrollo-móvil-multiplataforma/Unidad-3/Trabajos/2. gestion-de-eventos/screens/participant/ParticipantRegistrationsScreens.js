import { View, Text, TouchableOpacity, StyleSheet, FlatList } from "react-native";
import { SafeAreaView } from "react-native";
import { useContext } from "react";
import { AuthContext } from "../../context/AuthContext";

const datos = [{ nombre: "Concierto de Gustavo Cerati" }, { nombre: "ClubMediaFest" }]

const ParticipantProfileScreen = () => {
    const { logout } = useContext(AuthContext);

    return (
        <SafeAreaView style={styles.safeContainer}>
            <Text style={styles.sectionTitle}>📅 Inscripciones a eventos 📅</Text>
            {datos.length > 0 ? (
                <FlatList
                    data={datos}
                    keyExtractor={item => item.id}
                    contentContainerStyle={styles.listContainer}
                    renderItem={({ item }) => (
                        <View style={styles.viewPicker}>
                            <View style={styles.textContainer}>
                                <Text style={styles.titleCard}>{item.nombre}</Text>
                                <View>
                                    <TouchableOpacity
                                        style={styles.primaryButton}
                                    >
                                        <Text style={{ color: 'white' }}>Ver detalles</Text>
                                    </TouchableOpacity>

                                    <TouchableOpacity
                                        style={styles.primaryButton2}
                                    >
                                        <Text style={{ color: 'white' }}>Cancelar</Text>
                                    </TouchableOpacity>
                                </View>
                            </View>

                        </View>)}
                />
            ) : (
                <Text style={styles.noDataText}>No hay prospectos disponibles para contratar.</Text>
            )}
        </SafeAreaView>
    );
};

const styles = StyleSheet.create({
    safeContainer: {
        flex: 1,
        width: "100%",
        height: "100%",
        padding: 10,
    },
    listContainer: {
        flexGrow: 1,
        justifyContent: 'flex-start',
    },
    viewPicker: {
        flex: 1,
        marginBottom: 15,
        borderWidth: 1,
        borderColor: 'gray',
        borderRadius: 15,
        overflow: 'hidden',
        padding: 10,
        backgroundColor: "#fed797"
    },
    image: {
        width: 80,
        height: 80,
        marginRight: 10,
        borderRadius: 10,
    },
    textContainer: {
        flex: 1,
        flexDirection: 'row',
        justifyContent: 'space-between',
        alignItems: 'center',
    },
    text: {
        fontSize: 18,
        fontWeight: 'bold',
    },
    priceText: {
        fontSize: 16,
        color: 'green',
    },
    sectionTitle: {
        fontSize: 24,
        fontWeight: 'bold',
        marginBottom: 20,
        textAlign: 'center',
    },
    noDataText: {
        fontSize: 18,
        textAlign: 'center',
        marginTop: 20,
        color: 'gray',
    },
    primaryButton: {
        backgroundColor: '#0072B1',
        paddingVertical: 5,
        paddingHorizontal: 10,
        borderRadius: 8,
        alignItems: 'center',
    },
    primaryButtonText: {
        color: '#fff',
        fontSize: 18,
        fontWeight: 'bold',
    },
    primaryButton2: {
        backgroundColor: 'red',
        paddingVertical: 5,
        paddingHorizontal: 10,
        borderRadius: 8,
        alignItems: 'center',
    },
    titleCard:{ fontSize: 14, fontWeight: 'bold' },
});

export default ParticipantProfileScreen;