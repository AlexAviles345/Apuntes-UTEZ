import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        // Declarar variables
        Scanner leer = new Scanner(System.in);
        int numAlumnos;
        double media = 0;
        int contadorNotasSuperiores = 0; //Cuenta cuantos alumnos superan el promedio

        System.out.print("Ingrese el numero de alumnos en la clase: ");
        numAlumnos = leer.nextInt();
        System.out.println();

        double[] alumnosNotas = new double[numAlumnos];

        // Guarda la suma de las notas en variable media y en el arreglo, guarda las notas
        for(int i = 0; i < alumnosNotas.length; i++){
            System.out.print("Nota del alumno " + (i + 1) + ": ");
            alumnosNotas[i] = leer.nextDouble();
            media += alumnosNotas[i];
        }
        media /= numAlumnos; // Termina de calcular la media

        // Guarda las calificaciones superiores al promedio en otro arreglo
        int[] notasSuperiores = new int[alumnosNotas.length];
        String cadena2 = "";
        for(int i = 0; i < alumnosNotas.length; i++){
            if(alumnosNotas[i] > media){
                notasSuperiores[contadorNotasSuperiores] = i + 1;
                contadorNotasSuperiores++;
                cadena2 += "Alumno " + (i+1) + ": " + alumnosNotas[i] + "\n";
            }
        }

        String cadena = "";
        // Recorre el arreglo de las notas superiores a la media y las imprime una cadena
        for(int i = 0; i < contadorNotasSuperiores; i++){
            cadena += notasSuperiores[i];
            if(i == contadorNotasSuperiores - 2){
                cadena += " y " + notasSuperiores[i+1];
                break;
            }
            else if(contadorNotasSuperiores != 1){
                cadena += ", ";
            }
        }

        // Imprimir los resultados finales
        System.out.println("\nLa media del grupo es: " + media);
        System.out.println("\nAlumnos con notas superiores a la media: " +  cadena);
        System.out.println("\n" + cadena2);
    }
}
