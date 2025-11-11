import java.util.Scanner;

public class Gardens {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        double squareMeters = Double.parseDouble(scan.nextLine());
        double priceMeters = 7.61;
        double totalPrice = priceMeters * squareMeters;
        double discount = totalPrice * 18;
        double finalPrice = totalPrice - discount;
        System.out.printf("%.2f", totalPrice);
        System.out.printf("The final price is: %.2f lv.%n", finalPrice);
        System.out.printf("The final discount is: %.2f lv.%n", discount);

    }
}
