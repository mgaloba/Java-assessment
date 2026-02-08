// Dog კლასი – overriding
public class Dog extends Animal {

    @Override
    public void makeSound() {
        System.out.println("ძაღლი ყეფს");
    }

    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.makeSound();
    }
}
