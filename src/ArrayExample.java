// მასივთან მუშაობის მაგალითი
public class ArrayExample {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 15, 30, 25, 5};
        int sum = 0;

        // for ციკლი – ყველა ელემენტის შეკრება
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        System.out.println("ჯამი: " + sum);

        if (sum > 75) {
            System.out.println("ჯამი მეტია 75-ზე");
        } else {
            System.out.println("ჯამი არ არის 75-ზე მეტი");
        }
    }
}
