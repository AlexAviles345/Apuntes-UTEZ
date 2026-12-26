import React from 'react';
import { View, Text, Button, StyleSheet, Image } from 'react-native';

const torta = { name: 'Torta de milanesa', description: 'Crujiente milanesa de res o pollo, servida en pan artesanal con aguacate, frijoles, jitomate, lechuga y mayonesa. Acompañada de jalapeños y papas. ¡Sabor y tradición en cada bocado!' };

export default function HomeScreen({ navigation }) {
  return (
    <View style={styles.container}>
      <View style={{ padding: 20, backgroundColor: 'lightblue' }}>
        <View style={{ backgroundColor: 'white', padding: 10, alignItems: 'center'  }}>
          <Text style={styles.title}>Oferta del dia</Text>
          <Image
            source={require('../assets/torta-milanesa.webp')}
            style={{ width: 200, height: 200, marginBottom: "20px" }}
          />
          <Text style={styles.title}>{torta.name}</Text>
          <Text style={styles.datos}><Text style={{ fontWeight: 'bold' }}>Descripcion: </Text>{torta.description}</Text>
        </View>
      </View>
    </View>

  );
}

const styles = StyleSheet.create({
  container: { flex: 1, justifyContent: 'center', alignItems: 'center' },
  title: { fontSize: 24, fontWeight: 'bold', marginBottom: "10px" },
  text: { fontSize: 24, fontWeight: 'bold' },
});
