import java.util.Scanner;

public class ConvertUSD {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        double usd = Double.parseDouble(scan.nextLine());
        double exchangeRate = 1.79549;
        double bgn = usd * exchangeRate ;

        System.out.println(bgn);
    }
}
