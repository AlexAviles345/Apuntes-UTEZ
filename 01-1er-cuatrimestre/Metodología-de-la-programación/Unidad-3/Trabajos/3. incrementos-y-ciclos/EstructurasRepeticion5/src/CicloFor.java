public class CicloFor {
    public static void main(String[] args) throws Exception {
        for (int i = 1; i <= 50; i++) {
            if(i==1){
                //Imprime el asterisco al iniciar el ciclo
                System.out.print("*");
            }
            else{
                // Separa los numeros con guiones
                System.out.print("-");
            }
            // Imprime el numero que va en el ciclo
            System.out.print(i);
        }
    }
}
