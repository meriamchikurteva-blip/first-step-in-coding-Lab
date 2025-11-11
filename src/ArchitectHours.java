import java.util.Scanner;

public class ArchitectHours {
    static void main(String[] args) {
        Scanner scanner =  new Scanner(System.in);
        String architectName = scanner.nextLine();
        int numberOfProjects = Integer.parseInt(scanner.nextLine());
        int hoursPerProject = 3;
        int totalHours = numberOfProjects * hoursPerProject;
        if (numberOfProjects < 0 || numberOfProjects > 100) {
            System.out.println("Броят на проектите, които трябва да изготви е 0 и 100.");
            return;
        }

        System.out.println("Архитекът " + architectName + " се нуждае от " + totalHours + " часа да завърши " + numberOfProjects + " hпроекта.");
    }
}
