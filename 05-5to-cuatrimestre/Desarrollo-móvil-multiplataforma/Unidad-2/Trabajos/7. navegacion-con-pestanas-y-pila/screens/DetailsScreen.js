import React from 'react';
import { View, Text, StyleSheet } from 'react-native';

export default function DetailsScreen({ route }) {
  // Obtenemos los parámetros enviados desde Home
  //Recordando los conceptos de desestructuración que vimos antes.
  const { user } = route.params;

  return (
    <View style={styles.container}>
      <Text style={styles.text}>ℹ️ Details Screen</Text>
      <Text style={styles.info}>Nombre: {user.name}</Text>
      <Text style={styles.info}>Edad: {user.age}</Text>
    </View>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, justifyContent: 'center', alignItems: 'center' },
  text: { fontSize: 24, fontWeight: 'bold', marginBottom: 10 },
  info: { fontSize: 18 },
});
