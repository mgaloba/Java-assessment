// Person კლასი – ინახავს ადამიანის სახელს და ასაკს
public class Person {
    String name;
    int age;

    // კონსტრუქტორი
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // ადამიანის ინფორმაციის დაბეჭდვა
    public void printInfo() {
        System.out.println("სახელი: " + name + ", ასაკი: " + age);
    }
}

