public class Ejercicios {

    /*
      Ejercicio 1
      Caso base:
        Si el exponente es 0 (exponente == 0), devolvemos 1, ya que cualquier número elevado a la potencia 0 es 1.
      Caso recursivo:
        Multiplicamos la base por el resultado de la potencia de base elevado a exponente - 1 (llamada recursiva).
     *   
     */

   public int ejercicioUno( int base, int exp ){
      if( exp == 0 ){
         // Caso base
         return 1;
      }
      else{
         // Caso recursivo
         return base * ejercicioUno(base, exp - 1);
      }
   }


   /*
   Ejercicio 2

   Dada una cadena y un carácter, cuenta cuántas veces aparece ese carácter en la cadena utilizando recursión.
   
   Caso base: Si la cadena está vacía, devuelve 0.
   
   Caso recursivo: Si el primer carácter coincide con el carácter buscado, suma 1 y llama 
   recursivamente con el resto de la cadena.
   */

   public int ejercicioDos( String cadena, char letra){
      if( cadena.isEmpty()){
         // Caso base
         return 0;
      }
      else{
         // Caso recursivo
         if(cadena.charAt(0) == letra){
            return ejercicioDos(cadena.substring(1), letra) + 1;
         }
         else{
            return ejercicioDos(cadena.substring(1), letra);
         }
      }
   }


   /*

   Ejercicio 3:
   Escribe una función recursiva que calcule la longitud de una cadena sin utilizar métodos incorporados.
      Caso base: Si la cadena está vacía, devuelve 0.
      Caso recursivo: Retorna 1 más la longitud del resto de la cadena (es decir, sin el primer carácter).
    
    */

   public int ejercicioTres( String cadena ){
      if( cadena.isEmpty() ){
         // Caso base
         return 0;
      }
      else{
         // Caso recursivo
         return 1 + ejercicioTres(cadena.substring(1));
      }
   }


   /*

   Ejercicio 4:
   Dado un arreglo de enteros, escribe una función recursiva que calcule la suma de los números pares.Puntos clave:
      Caso base: Si el arreglo está vacío, devuelve 0.
      Caso recursivo: Si el primer número es par, súmalo y llama recursivamente para el resto del arreglo.
    
    */

   public int ejercicioCuatro( int[] numeros ){
      if ( numeros.length == 0) {
         // Caso base
         return 0;
      }
      else{
         // Caso recursivo
         int [] arregloReducido = new int[numeros.length-1];
         
         for( int i = 1; i < numeros.length; i++){
            arregloReducido[i-1] = numeros[i];
         }

         if(numeros[0] % 2 == 0){
            return numeros[0] + ejercicioCuatro(arregloReducido);
         }else{
            return ejercicioCuatro(arregloReducido);
         }
      }
   }
}
