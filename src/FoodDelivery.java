import java.util.Scanner;

public class FoodDelivery {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int ChikenMenu = Integer.parseInt(scanner.nextLine());
        int FishMenu = Integer.parseInt(scanner.nextLine());
        int VegetarianMenu = Integer.parseInt(scanner.nextLine());

        double ChikenMenuPrice = 10.35;
        double FishMenuPrice = 12.40;
        double VegetarianMenuPrice = 8.15;

        double totalChiken = ChikenMenu * ChikenMenuPrice;
        double totalFish = FishMenu * FishMenuPrice;
        double totalVegetarian = VegetarianMenu * VegetarianMenuPrice;

        double totalMenuPrice = totalChiken + totalFish + totalVegetarian;

        double dessertPrice = totalMenuPrice * 0.20;

        double deliveryPrice = 2.50;

        double totalPrice = totalMenuPrice + dessertPrice + deliveryPrice;

        System.out.printf("%.2f%n", totalPrice);

    }
}
