import React from 'react';
import { View, Text, Button, StyleSheet, ScrollView, SafeAreaView } from 'react-native';
import { Image } from 'react-native';


export default function NosotrosScreen({ navigation }) {
  return (
    <View style={styles.container}>
      <Text style={styles.title}>✨ Sobre nosotros ✨</Text>
      <Text style={styles.datos}>Un rincón de sabor donde la tradición y la calidad se encuentran. Especialistas en tortas, antojitos y comida mexicana, ofrecemos ingredientes frescos y recetas caseras que conquistan el paladar. ¡Ven y disfruta el auténtico sabor!</Text>
    </View>

  );
}

const styles = StyleSheet.create({
  container: { flex: 1, justifyContent: 'center', alignItems: 'center', padding: 25 },
  title: { fontSize: 24, fontWeight: 'bold', marginBottom: "10px" },
  datos: { fontSize: 20, marginBottom: "30px" }
});