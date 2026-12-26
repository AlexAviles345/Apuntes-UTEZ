import React from 'react';
import { View, Text, Button, StyleSheet } from 'react-native';

export default function HomeScreen({ navigation }) {
  const user = {
    name: 'Juan Pérez',
    age: 28,
  };

  return (
    <View style={styles.container}>
      <Text style={styles.text}>🏠 Home Screen</Text>
      
      {/* Enviamos el objeto 'user' como parámetro */}
      <Button
        title="Go to Details"
        onPress={() => navigation.navigate('Details', { user })}
      />
    </View>
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, justifyContent: 'center', alignItems: 'center' },
  text: { fontSize: 24, fontWeight: 'bold' },
});
