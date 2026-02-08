// constructor overloading-ის მაგალითი
public class Car {

    String brand;
    int year;
    String color;

    // 1 კონსტრუქტორი
    public Car(String brand) {
        this.brand = brand;
    }

    // 2 კონსტრუქტორი
    public Car(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    // 3 კონსტრუქტორი
    public Car(String brand, int year, String color) {
        this.brand = brand;
        this.year = year;
        this.color = color;
    }

    public void printInfo() {
        System.out.println(brand + " " + year + " " + color);
    }

    public static void main(String[] args) {
        Car c1 = new Car("BMW");
        Car c2 = new Car("Audi", 2020);
        Car c3 = new Car("Toyota", 2022, "თეთრი");

        c1.printInfo();
        c2.printInfo();
        c3.printInfo();
    }
}

