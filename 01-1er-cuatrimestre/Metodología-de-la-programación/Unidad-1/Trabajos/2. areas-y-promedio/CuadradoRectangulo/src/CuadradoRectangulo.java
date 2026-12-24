import java.util.Scanner;

public class CuadradoRectangulo {
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);
        double base, altura, area;
        String figura;

        System.out.print("Ingrese la medida de la base: ");
        base = leer.nextDouble();
        System.out.print("Ingrese la medida de la altura: ");
        altura = leer.nextDouble();

        if(base == altura){
            figura = "cuadrado";
        }
        else{
            figura = "rectangulo";
        }
        
        area = base * altura;

        System.out.println("\nSu figura es un " + figura);
        System.out.println("El area del " + figura + " es: " + area + " unidades cuadradas");
    }
}
