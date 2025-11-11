import java.util.Scanner;

public class Repainting {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);

        int Nylon = Integer.parseInt(scanner.nextLine());
        int Paint = Integer.parseInt(scanner.nextLine());
        int PaintThinner = Integer.parseInt(scanner.nextLine());
        int hours = Integer.parseInt(scanner.nextLine());

        double NylonPrice = 1.50;
        double PaintPrice = 14.50;
        double PaintThinnerPrice = 5.00;
        double bags = 0.40;

        double totalNylon = (Nylon + 2) * NylonPrice;
        double totalPaint = (Paint + Paint * 0.10) * PaintPrice;
        double totalPaintThinner = PaintThinner * PaintThinnerPrice;

        double totalMaterials = totalNylon + totalPaint + totalPaintThinner + bags;
        double workerCosts = (totalMaterials * 0.30) * hours;
        double totalSum = totalMaterials + workerCosts;

        System.out.printf("%.2f", totalSum);

    }
}
