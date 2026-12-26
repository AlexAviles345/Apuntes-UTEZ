import React from 'react';
import { View, Text, Button, StyleSheet, ScrollView, SafeAreaView, TouchableOpacity, ActivityIndicator } from 'react-native';
import { Image } from 'react-native';
import { useContext, useEffect, useState } from "react";
import { AuthContext } from "../../context/AuthContext";
import { RadioButton } from 'react-native-paper';

import api from '../../config/api';


const AdminDetallesCitaScreen = ({ route }) => {
  const { logout } = useContext(AuthContext);

  const { item } = route.params;

  const [pokemon, setPokemon] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchPokemon = async () => {
      try {
        const response = await api.get(`https://pokeapi.co/api/v2/pokemon/${item.name}`);
        setPokemon(response.data);
      } catch (error) {
        console.error('Error fetching Pokémon:', error);
      } finally { 
        setLoading(false);
      }
    };

    fetchPokemon();
  }, []);

  return (
    <SafeAreaView>
      {loading ? (
        <ActivityIndicator size="large" color="#FF5733" />
      ) : (

        <ScrollView style={{ padding: 20 }}>

          <View style={styles.container}>
            <Text style={styles.title}>✨ {pokemon.name} ✨</Text>
            <Image
              source={{ uri: pokemon.sprites.front_default }}
              style={{ width: 200, height: 200, marginBottom: "20px" }}
              borderRadius={100}
            />

            <Text style={styles.etiqueta}> Id: {pokemon.id}</Text>

            <Text style={styles.etiqueta}> Altura: { pokemon.height } </Text>

            <Text style={styles.etiqueta}> Peso: { pokemon.weight } </Text>
            
            <Text style={styles.etiqueta}> Experiencia base: { pokemon.base_experience } </Text>

          </View>

        </ScrollView>

      )}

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

export default AdminDetallesCitaScreen;