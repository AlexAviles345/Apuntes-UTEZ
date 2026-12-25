public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        Box<String> stringbox = new Box<>();
        stringbox.setItem("La caja contiene un String");
        System.out.println(stringbox.getItem());
        Box<Integer> intBox = new Box<>();
        intBox.setItem(2);
        System.out.println(intBox.getItem());
    }
}
