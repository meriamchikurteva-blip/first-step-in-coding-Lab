import java.util.Scanner;

public class Radians {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        double radians = scan.nextDouble();
        double degrees = radians * 180/Math.PI;
        System.out.println(degrees);
    }
}
