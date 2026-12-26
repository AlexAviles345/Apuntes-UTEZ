/*IMPORTACIONES*/
import { StyleSheet, Text, View } from 'react-native';
import { TouchableOpacity } from 'react-native';
import { TextInput } from 'react-native';
import { FlatList, SectionList } from 'react-native';
import { Image } from 'react-native';

/*****************/


/*FUNCIÓN PRINCIPAL*/
export default function CarritoScreen() {
  return (
    <View style={styles.container}>
      <Text style={{ fontWeight: 'bold', textAlign: 'center', fontSize: 35, paddingBottom: '30px' }}>Carrito</Text>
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