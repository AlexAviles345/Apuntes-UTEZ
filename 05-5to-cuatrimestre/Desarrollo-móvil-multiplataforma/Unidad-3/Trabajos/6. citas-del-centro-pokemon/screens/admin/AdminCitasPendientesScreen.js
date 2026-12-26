import { ActivityIndicator, Image, View, Text, TouchableOpacity, StyleSheet, FlatList } from "react-native";
import { useContext, useEffect, useState } from "react";
import { AuthContext } from "../../context/AuthContext";

import api from '../../config/api';


const AdminCitasPendientesScreen = ({ navigation }) => {
  const { logout } = useContext(AuthContext);

  const [pokemon, setPokemon] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchPokemon = async () => {
      try {
        const response = await api.get('https://pokeapi.co/api/v2/pokemon?limit=20');
        setPokemon(response.data.results);
      } catch (error) {
        console.error('Error fetching Pokémon:', error);
      } finally {
        setLoading(false);
      }
    };

    fetchPokemon();
  }, []);

  return (

    <View style={styles.container}>

      {loading ? (
        <ActivityIndicator size="large" color="#FF5733" />
      ) : (

        <View style={styles.container}>
          <Text style={styles.title}>📝 Citas agendadas 📝</Text>

          <TouchableOpacity style={styles.logoutButton} onPress={logout}>
            <Text style={{ color: 'white' }}>Cerrar Sesión</Text>
          </TouchableOpacity>

          <FlatList
            style={{ marginTop: 20, width: "80%" }}
            data={pokemon}
            keyExtractor={(item, index) => item.id}
            renderItem={({ item, index }) => (
              <View style={{ flexDirection: 'row', alignItems: 'center', margin: 30, backgroundColor: 'orange', width: 350, height: 100, borderRadius: 20, padding: 0 }}>
                <Image
                  style={{ width: 100, height: 100, borderRadius: 10, margin: 20 }}
                  source={{ uri: `https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/${index + 1}.png` }}
                />
                <View style={{ flex: 1 }}>
                  <Text style={{ fontWeight: 'bold', fontSize: 20 }}>{item.name}</Text>

                  <View>
                    <TouchableOpacity style={styles.primaryButton} onPress={() => navigation.navigate('Detalles', { item })}>
                      <Text style={{ color: 'white' }}>Ver Detalles</Text>
                    </TouchableOpacity>
                  </View>
                </View>

              </View>
            )}
          />
        </View>

      )}


    </View>
  );
};

const styles = StyleSheet.create({
  container: { flex: 1, alignItems: "center" },
  text: { fontSize: 30, borderRadius: 10, padding: 10, margin: 10, justifyContent: 'center', alignItems: 'center' },
  card: {
    backgroundColor: "#fefdb8",
    padding: 20,
    marginVertical: 8,
    marginHorizontal: 16,
    borderRadius: 10,
    borderWidth: 1,
  },
  titleCard: { fontSize: 16, fontWeight: 'bold' },
  title: { fontSize: 24, fontWeight: 'bold', marginHorizontal: 20, marginTop: 20 },
  primaryButton: {
    backgroundColor: '#0072B1',
    paddingVertical: 5,
    paddingHorizontal: 10,
    borderRadius: 8,
    alignItems: 'center',
    marginTop: 10,
    marginRight: 10
  },
  logoutButton: {
    backgroundColor: 'red',
    paddingVertical: 10,
    paddingHorizontal: 20,
    borderRadius: 8,
    alignItems: 'center',
    marginTop: 10
  }
});

export default AdminCitasPendientesScreen;
