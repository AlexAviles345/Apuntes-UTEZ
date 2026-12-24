public class NumerosConsecutivos {
    public static void main(String[] args) throws Exception {
        // Definir variables
        int num1 = 0, num2 = 0, num3 = 0;
        boolean suman75 = false;

        //Ciclo para buscar los numeros
        for(int i = 1; i <= 25; i++){
            num1 = i;
            num2 = i + 1;
            num3 = i + 2;
            // Si la suma de esos numeros son 75, entonces si son los que buscamos
            if( num1 + num2 + num3 == 75){
                suman75 = true;
                break;
            }
        }

        // Imprimir los numeros en pantalla
        System.out.println("\nLos numeros consecutivos que sumados dan 75 son: " + num1 + ", " + num2 + " y " + num3 + "\n");
    }
}
