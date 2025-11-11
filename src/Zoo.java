import java.util.Scanner;

public class Zoo {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int dogFood = scanner.nextInt();
        int catFood = scanner.nextInt();
        double dogFoodPrice = 2.5;
        double catFoodPrice = 4;
        if (dogFood < 0 || dogFood > 100 || catFood < 0 || catFood > 100) {
            System.out.println("Броят на опаковките трябва да е между 0 и 100");
            return;
        }
        double totalFoodPrice = dogFood * dogFoodPrice + catFood * catFoodPrice;
        System.out.printf("%.1f lv.%n", totalFoodPrice);
    }
}
