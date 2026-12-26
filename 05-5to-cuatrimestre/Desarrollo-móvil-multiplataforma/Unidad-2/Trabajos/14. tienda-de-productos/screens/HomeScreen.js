import React from 'react';
import { View, Text, Button, StyleSheet } from 'react-native';
import { TouchableOpacity } from 'react-native';
import { TextInput } from 'react-native';
import { FlatList, SectionList } from 'react-native';
import { Image } from 'react-native';
import { SafeAreaView, ScrollView } from 'react-native';
import { useState } from 'react';

const productos = [
  { id: 1, nombre: "Sabritas", precio: "$19", imagen: "../assets/sabritas.webp", descripcion: "Es la botana frita más icónica y favorita de los mexicanos, debido a su increíble sabor y naturalidad. Están preparadas únicamente con tres ingredientes: papa, aceite y un toque de sal, para crear una inigualable experiencia." },
  { id: 2, nombre: "Churrumais", precio: "$15", imagen: "../assets/churrumais.webp", descripcion: "Deliciosas frituras hechas con harina de maíz, chile y un toque de limón para un sabor único y refrescante. Experimenta la perfecta combinación de sabores en cada bocado." },
  { id: 3, nombre: "Fritos", precio: "$19", imagen: "../assets/fritos.webp", descripcion: "iene una textura crujiente y un rico sabor para satisfacer a todos los paladares. La Botana Fritos de maíz nixtamalizado con sal y sabor a limón es ideal para disfrutar en esos momentos de hambre." }
];


/*FUNCIÓN PRINCIPAL*/
export default function HomeScreen({ navigation }) {
  return (

    <View style={styles.container}>
      <Text style={{ textAlign: 'center' }}>Productos</Text>
      <View>
        <FlatList
          data={productos}
          keyExtractor={product => product.id}
          renderItem={({ item: product }) =>

            <TouchableOpacity
              style={{ backgroundColor: '#ffb833', padding: 10, margin: 20 }}
              onPress={() => navigation.navigate('ProductDetails', { product })}
            >
              <View>
                {product.nombre}
                <Text style={{ color: 'white' }} >Ver más detalles</Text>
              </View>
            </TouchableOpacity>

          }
        />
      </View>

    </View>


  );
}


/*ESTILOS*/
const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#fff',
    flexDirection: 'column',
    justifyContent: 'center',
    alignItems: 'center'
  },
  login: {
    backgroundColor: '#fff7d9',
    width: '80%',
    padding: '20px',
    borderRadius: '25px',
    borderWidth: '20px',
    borderColor: '#FFD855',
    boxShadow: '5px 5px 10px'
  },
  carrito: {
    backgroundColor: 'green', padding: 10
  }

});
/*****************/