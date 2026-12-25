import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {
        int[] arreglo = {1,2,3,4,5};
        System.out.println(arreglo);
        System.out.println("for normal");
        for(int i = 0; i < arreglo.length; i++){
            System.out.print(arreglo[i]);
        }
        System.out.println("\nfor each");
        int suma = 0;
        for (int num : arreglo) {
            suma+=num;
            System.out.print(num);
        }
        System.out.println("\n------------------------------");
        System.out.println("La suma del arreglo anterior es: " + suma);
        System.out.println("Usando Arrays de java utils");
        System.out.println(Arrays.toString(arreglo));
        System.out.println("------------------------------");
        Person[] arrayPerson2 = new Person[5];
        Person p1 = new Person("Ana",29);
        Person p2 = new Person("Beto",20);
        Person p3 = new Person("Carla",20);
        Person p4 = new Person("Diego",18);
        Person p5 = new Person("Elena",19);
        arrayPerson2[0] = p1;
        arrayPerson2[1] = p2;
        arrayPerson2[2] = p3;
        arrayPerson2[3] = p4;
        arrayPerson2[4] = p5;
        // Imprimir cada objeto de persona(nombre y edad) usando foreach
        for (Person person : arrayPerson2) {
            System.out.println("nombre: " + person.getName());
            System.out.println("edad: " + person.getAge());
        }
        System.out.println("------------------------------");
        // Determinar el numero mas grande de un arreglo de int usando for each
        int[] arreglo2 = {4,9,1,2,7};
        int mayor = 0;
        for (int num : arreglo2) {
            if (num > mayor)
                mayor = num;
        }
        System.out.println("El numero mayor del arreglo2 es = " + mayor);
    }
}
