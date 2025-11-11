import java.util.Scanner;

public class Aquarium {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int length = Integer.parseInt(scanner.nextLine());
        int Width = Integer.parseInt(scanner.nextLine());
        int height = Integer.parseInt(scanner.nextLine());
        double percent = Double.parseDouble(scanner.nextLine());

        double volumeCentimeters = length * Width * height;
        double volumeLitres = volumeCentimeters / 1000 ;
        double usedSpace = percent / 100;

        double totalLitres = volumeLitres * (1 - usedSpace);

        System.out.printf("%.6f%n", totalLitres);





    }
}
