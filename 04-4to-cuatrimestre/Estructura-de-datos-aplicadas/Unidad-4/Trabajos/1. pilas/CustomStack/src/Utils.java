public class Utils {
    public static void main(String[] args) {
        // Invertir una cadena de texto
        System.out.println("\nInvertir una cadena de texto");
        String palabra = "Hola mundo";

        System.out.println("palabra: " + palabra);

        System.out.println("La palabra invertida es: " + invertirCadena(palabra));

        // Verificar balance de parentesis
        System.out.println("\nVerificar balance de parentesis");
        String expresion1 = "(a+b) * (c+d)";
        String expresion2 = "((a+b)";

        System.out.println("Expresion 1: " + expresion1);
        System.out.println("La expresion 1 esta balanceada?: " + esBalanceado(expresion1));

        System.out.println("Expresion 2: " + expresion2);
        System.out.println("La expresion 2 esta balanceada?: " + esBalanceado(expresion2));
    }

    public static String invertirCadena(String cadena){
        Pila<String> pila = new Pila<>(cadena.length());
        String cadenaInvertida = "";

        // Se agrega cada caracter de la frase a la pila
        for (int i = 0; i < cadena.length(); i++) {
            char c = cadena.charAt(i);
            pila.push(c+"");
        }

        // Se extrae cada caracter de la pila
        for (int i = 0; i < cadena.length(); i++) {
            cadenaInvertida += pila.pop();
        }

        return cadenaInvertida;
    }

    public static boolean esBalanceado(String expresion){
        Pila<Character> pila = new Pila<>(expresion.length());
        boolean balanceado = false;

        for (int i = 0; i < expresion.length(); i++) {
            if(expresion.charAt(i) == '('){
                pila.push(expresion.charAt(i));
            }
            if(expresion.charAt(i) == ')'){
                pila.pop();
            }
        }
        
        if(pila.isEmpty()){
            balanceado = true;
        }

        return balanceado;

    }
}
