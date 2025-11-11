import java.util.Scanner;

public class Deposits {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        double depositAmount = Double.parseDouble(scan.nextLine());
        int months = Integer.parseInt(scan.nextLine());
        double annualInterestRate = Double.parseDouble(scan.nextLine());
        if (depositAmount < 100 || depositAmount > 10000 || months < 1 || months > 12 || annualInterestRate < 0 || annualInterestRate > 100) {
            return;
        }
        double totalAmount = depositAmount + months * ((depositAmount * annualInterestRate / 100) / 12);
            System.out.printf("%.2f%n", totalAmount);
        }
}
