/*IMPORTACIONES*/
import { StyleSheet, Text, View } from 'react-native';
import { TouchableOpacity } from 'react-native';
import { TextInput } from 'react-native';
/*****************/

/*FUNCIÓN PRINCIPAL*/
export default function App() {
  return (
    <View style={styles.container}>
      <View style={styles.login}>
        <Text style={{ textAlign: 'center', fontSize: 30 }}>Iniciar Sesión</Text>
        <Text>Ingresa tu correo:</Text>
        <TextInput
          style={{ borderWidth: 1, padding: 5 }}
          placeholder="juanito@example.com"
        />
        <Text>Ingresa tu contraseña:</Text>
        <TextInput
          style={{ borderWidth: 1, padding: 5 }}
          placeholder="***********"
        />
        <TouchableOpacity
          style={{ backgroundColor: 'green', padding: 10 }}
          onPress={() => alert('¡Presionado!')}
        >
          <Text style={{ textAlign: 'center', color: 'white' }}>Ingresar</Text>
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
    backgroundColor: '#feffda',
    width: '80%',
    padding: '20px'
  }
});
/*****************/