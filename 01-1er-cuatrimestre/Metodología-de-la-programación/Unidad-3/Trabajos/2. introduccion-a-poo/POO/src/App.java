public class App {
    public static void main(String[] args) throws Exception {

        Dog myDog = new Dog("Balto", 7, "Pastor aleman");
        Cat myCat = new Cat("Garfield", 5, "Naranja");

        System.out.println("My dog´s name is: " + myDog.getName());
        myDog.eat();
        myDog.makeSound();

        System.out.println("My cat´s name is: " + myCat.getName());
        myCat.eat();
        myCat.makeSound();

        // Esto es lo nuevo que se agregó al codigo
        Animal myAnimal = new Animal("Firulais", 20);
        System.out.println("My animal name is: " + myAnimal.getName());
        myAnimal.makeSound();
    }
}
