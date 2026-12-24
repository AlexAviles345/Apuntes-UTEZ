public class Dog extends Animal {
    private String breed;

    Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;

    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " it´s barking");
    }

}
