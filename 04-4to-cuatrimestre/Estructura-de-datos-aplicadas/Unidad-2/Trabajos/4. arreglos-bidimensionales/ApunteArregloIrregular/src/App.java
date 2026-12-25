public class App {
    public static void main(String[] args) throws Exception {
        int[][] arrayB2 = {{1,2,3},
                            {4,5,6,7,8,9},
                            {8,1}};

        for (int i = 0; i < arrayB2.length; i++) { // Filas
            for (int j = 0; j < arrayB2[i].length; j++) { // Columnas
                System.out.print(arrayB2[i][j]);
            }
            System.out.println();
        }

        System.out.println(arrayB2[2][2]);
    }
}
