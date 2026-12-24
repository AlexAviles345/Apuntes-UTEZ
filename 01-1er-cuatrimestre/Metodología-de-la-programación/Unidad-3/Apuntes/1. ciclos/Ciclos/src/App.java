public class App {
    public static void main(String[] args) throws Exception {
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        int x = 1;
        while (x <= 5) {
            System.out.println(x);
            x++;
        }

        int y = 1;
        do {
            System.out.println(y);
            y++;
        } while (y <= 5);
    }
}
