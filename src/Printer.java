// method overloading-ის მაგალითი
public class Printer {

    // int მასივის დაბეჭდვა
    public void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    // String მასივის დაბეჭდვა
    public void printArray(String[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    public static void main(String[] args) {
        Printer printer = new Printer();

        int[] numbers = {1, 2, 3, 4};
        String[] words = {"Java", "QA", "Automation"};

        printer.printArray(numbers);
        printer.printArray(words);
    }
}

