public class Animal {

    private String name;
    private int age;

    Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void makeSound() {
        System.out.println(getName() + " Esta emitiendo un sonido");
    }

    public void eat() {
        System.out.println(getName() + " Esta comiendo");
    }

}