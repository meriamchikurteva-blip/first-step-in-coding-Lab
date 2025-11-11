import java.util.Scanner;

public class StudyMaterials {
    public static void main(String[] args) {
    Scanner scanner=new Scanner(System.in);

        int pensCount = Integer.parseInt(scanner.nextLine());
        int markersCount = Integer.parseInt(scanner.nextLine());
        int preparationLiters = Integer.parseInt(scanner.nextLine());
        double percentageDiscount = Integer.parseInt(scanner.nextLine());

    double pensPrice = 5.80;
    double markersPrice  = 7.20;
    double preparationPrice = 1.20;

        if (pensPrice > 100 || markersPrice < 0 || markersPrice > 100 || preparationPrice < 0 || preparationPrice > 50 || percentageDiscount < 0 || percentageDiscount > 100){
            return;
        }
        double totalWithoutDiscount = (pensCount * pensPrice) + (markersCount * markersPrice) + (preparationLiters *  preparationPrice);
        double discount = totalWithoutDiscount * percentageDiscount / 100;
        double totalWithDiscount = totalWithoutDiscount - discount;

        System.out.printf("%.2f%n", totalWithDiscount);
    }
}


