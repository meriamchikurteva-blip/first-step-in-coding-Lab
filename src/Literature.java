import java.util.Scanner;

public class Literature {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int totalPages = Integer.parseInt(scan.nextLine());
        int pagesPerHours = Integer.parseInt(scan.nextLine());
        int days = Integer.parseInt(scan.nextLine());

        if (totalPages < 1 || totalPages > 1000 || pagesPerHours < 1 || pagesPerHours > 1000 || days < 1 || days > 1000) {
            return;
        }
        double totalTime= (double)totalPages / pagesPerHours;
        double hoursPerDay = totalTime / days;

        System.out.printf("%.0f%n", hoursPerDay);
    }
}
