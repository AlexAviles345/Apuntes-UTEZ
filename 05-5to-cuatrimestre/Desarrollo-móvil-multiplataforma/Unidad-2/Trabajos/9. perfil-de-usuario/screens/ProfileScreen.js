import React from 'react';
import { View, Text, Button, StyleSheet, ScrollView, SafeAreaView } from 'react-native';
import { Image } from 'react-native';


export default function ProfileScreen({ navigation }) {
  return (

    <SafeAreaView>
      <ScrollView style={{ padding: 20 }}>
      <View style={styles.container}>
            <Text style={styles.title}>✨ Mi perfil ✨</Text>
            <Image
              source={require('../assets/perrito.webp')}
              style={{ width: 200, height: 200, borderRadius: '100%', marginBottom: "20px"}}
            />
            <Text style={styles.datos}> <strong>Nombre de usuario:</strong> Alex Aviles</Text>
            <Text style={styles.datos}> <strong>Correo electrónico:</strong> alex@example.com</Text>
            <Button title="Editar Perfil" onPress={{}} />
          </View>
      </ScrollView>
    </SafeAreaView>

  );
}

const styles = StyleSheet.create({
  container: { flex: 1, justifyContent: 'center', alignItems: 'center' },
  title: { fontSize: 24, fontWeight: 'bold', marginBottom: "10px" },
  datos: { fontSize: 20, marginBottom: "30px" }
});