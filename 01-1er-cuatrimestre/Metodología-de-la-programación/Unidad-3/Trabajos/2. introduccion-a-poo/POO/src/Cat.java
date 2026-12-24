public class Cat extends Animal {
    private String color;

    Cat(String name, int age, String color) {

        super(name, age);
        this.color = color;

    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " it's meowing");
    }

}