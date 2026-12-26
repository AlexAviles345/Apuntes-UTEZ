/*IMPORTACIONES*/
import { StyleSheet, Text, View } from 'react-native';
import { TouchableOpacity } from 'react-native';
import { TextInput } from 'react-native';
import { FlatList, SectionList } from 'react-native';
import { Image } from 'react-native';

/*****************/
//const papitas = require("./assets/sabritas.webp");

const datos2 = [
  { title: 'Descripción', data: ['Es la botana frita más icónica y favorita de los mexicanos, debido a su increíble sabor y naturalidad. Están preparadas únicamente con tres ingredientes: papa, aceite y un toque de sal, para crear una inigualable experiencia.'] }
];

/*FUNCIÓN PRINCIPAL*/
export default function ConfigurationScreen() {
  return (
    <View style={styles.container}>
      <Text style={{ fontWeight: 'bold', textAlign: 'center', fontSize: 35, paddingBottom: '30px' }}>Configuración</Text>
    </View>
  );
}
/*****************/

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