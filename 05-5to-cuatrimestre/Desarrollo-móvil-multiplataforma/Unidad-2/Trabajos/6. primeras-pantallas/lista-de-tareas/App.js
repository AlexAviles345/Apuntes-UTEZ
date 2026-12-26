/*IMPORTACIONES*/
import { StyleSheet, Text, View } from 'react-native';
import { TouchableOpacity } from 'react-native';
import { TextInput } from 'react-native';
import { FlatList, SectionList } from 'react-native';
/*****************/

const datos2 = [
  { title: 'Frontend', data: ['Realizar una interfaz bonita para la aplicacion'] },
  { title: 'Backend', data: ['Se debe realizar un backend todo chido para mañana'] },
  { title: 'Pasear al perro', data: ['Se debe de pasear a Firulais'] }
];

/*FUNCIÓN PRINCIPAL*/
export default function App() {
  return (
    <View style={styles.container}>
      <View style={styles.login}>
        <Text style={{ fontWeight: 'bold', textAlign: 'center', fontSize: 30, paddingBottom: '30px' }}>Mis tareas</Text>

        <SectionList
          sections={datos2}
          keyExtractor={(item, index) => item + index}
          renderItem={({ item }) => <Text style={{ padding: 5, paddingBottom: '10px' }}>{item}</Text>}
          renderSectionHeader={({ section: { title } }) => (
            <Text style={{ fontWeight: 'bold', fontSize: 16 }}>• {title}</Text>
          )}
        />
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
    padding: '20px',
    borderRadius: '25px',
    borderWidth: '20px',
    borderColor: '#FFD855',
    boxShadow: '5px 5px 10px'
  }
});
/*****************/