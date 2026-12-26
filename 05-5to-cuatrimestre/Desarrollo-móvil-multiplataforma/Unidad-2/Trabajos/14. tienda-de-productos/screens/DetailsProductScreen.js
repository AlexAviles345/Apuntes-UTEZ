/*IMPORTACIONES*/
import { StyleSheet, Text, View } from 'react-native';
import { TouchableOpacity } from 'react-native';
import { TextInput } from 'react-native';
import { FlatList, SectionList } from 'react-native';
import { Image } from 'react-native';

/*****************/
//const papitas = require("./assets/sabritas.webp");


/*FUNCIÓN PRINCIPAL*/
export default function DetailsProductScreen({ route }) {
  // Obtenemos los parámetros enviados desde Home
  // Recordando los conceptos de desestructuración que vimos
  const { product } = route.params;
  
  const papita = images[product.imagen];  // Mapea la imagen

  return (
    <View style={styles.container}>
      <View style={styles.login}>
        <Text style={{ fontWeight: 'bold', textAlign: 'center', fontSize: 35, paddingBottom: '30px' }}>{product.nombre}</Text>

        <View style={{alignItems: 'center' }}>
          <Image
            source={papita}
            style={{ width: 200, height: 200 }}
          />
        </View>

        <Text style={{ fontWeight: 'bold', textAlign: 'center', fontSize: 25, paddingBottom: '30px' }}>{product.precio}</Text>

        <Text style={{ fontWeight: 'bold', fontSize: 16 }}>Descripcion</Text>
        <Text style={{ fontWeight: 'bold', fontSize: 16 }}>{product.descripcion}</Text>

        <TouchableOpacity
          style={styles.carrito}
          onPress={() => alert('Agregado al carrito correctamente!')}
        >
          <Text style={{ color: 'white', textAlign: 'center' }}>Agregar al carrito</Text>
        </TouchableOpacity>

      </View>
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