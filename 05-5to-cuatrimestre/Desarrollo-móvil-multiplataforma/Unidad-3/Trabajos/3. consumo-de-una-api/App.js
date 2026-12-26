import React from 'react';
import { SafeAreaView, Text, StyleSheet } from 'react-native';
import PokemonList from './src/components/PokemonList';

export default function App() {
  return (
    <SafeAreaView style={styles.container}>
      <Text style={styles.header}>Lista de Pokémon</Text>
      <PokemonList />
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#F5F5F5',
  },
  header: {
    fontSize: 24,
    fontWeight: 'bold',
    textAlign: 'center',
    marginTop: 20,
  },
});