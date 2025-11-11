import java.util.Scanner;

public class basketballEquipment {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int annualFee =  Integer.parseInt(scanner.nextLine());
        scanner.close();

        double fee = annualFee;
        double BasketballShoes = fee * 0.60;
        double BasketballEquipment = BasketballShoes * 0.80;
        double BasketballBall = BasketballEquipment / 4.0;
        double BasketballAccessories = BasketballBall / 5.0;

        double total = fee + BasketballShoes + BasketballEquipment + BasketballBall + BasketballAccessories;
        System.out.printf("%.2f%n", total);

    }
}
