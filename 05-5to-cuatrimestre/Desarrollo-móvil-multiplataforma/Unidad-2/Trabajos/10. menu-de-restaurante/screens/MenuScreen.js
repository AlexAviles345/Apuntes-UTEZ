import React from 'react';
import { View, Text, Button, StyleSheet, ScrollView, SafeAreaView } from 'react-native';
import { Image, FlatList } from 'react-native';

const products = [{ id:1, name: 'Torta de milanesa', price: '$30', description: 'Crujiente milanesa de res o pollo, servida en pan artesanal con aguacate, frijoles, jitomate, lechuga y mayonesa. Acompañada de jalapeños y papas. ¡Sabor y tradición en cada bocado!' },
{ id:2, name: 'Tacos de pastor', price: '$15', description: 'Tacos de pastor con tortilla de maíz, cebolla, cilantro y piña. ¡El sabor de la tradición en cada bocado!' },
{ id:3, name: 'Enchiladas', price: '$25', description: 'Enchiladas de pollo bañadas en salsa verde, acompañadas de arroz y frijoles. ¡El sabor de la tradición en cada bocado!' },
{ id:4, name: 'Tacos de barbacoa', price: '$20', description: 'Tacos de barbacoa con tortilla de maíz, cebolla, cilantro y salsa de chile. ¡El sabor de la tradición en cada bocado!' },
];


export default function MenuScreen({ navigation }) {
  return (

    <SafeAreaView>
      <ScrollView style={{ padding: 20 }}>

        <FlatList
          data={products}
          keyExtractor={item => item.id.toString()}
          renderItem={({ item }) =>

            <View style={styles.modal}>
              <Text style={styles.datos}><Text style={{ fontWeight: 'bold' }}>Nombre: </Text>{item.name}</Text>
              <Text style={styles.datos}><Text style={{ fontWeight: 'bold' }}>Descripcion: </Text>{item.description}</Text>
              <Text style={styles.datos}><Text style={{ fontWeight: 'bold' }}>Precio: </Text>{item.price}</Text>
            </View>

          }
        />

      </ScrollView>
    </SafeAreaView>

  );
}

const styles = StyleSheet.create({
  container: { flex: 1, justifyContent: 'center'},
  title: { fontSize: 24, fontWeight: 'bold', marginBottom: "10px" },
  datos: { fontSize: 20, marginBottom: "30px" },
  modal: { backgroundColor: '#ecb65e', padding: 22, justifyContent: 'center', borderRadius: 4, marginBottom: 40},
});