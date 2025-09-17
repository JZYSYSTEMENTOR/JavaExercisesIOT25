package IF;
import java.util.Scanner;

public class If3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Mata in temperaturen tagen från en febertermometer: ");
        double temperature = scanner.nextDouble();

        if (temperature > 39.5)
            System.out.println("Du bör uppsöka läkare.");
        else if (temperature > 37.8)
            System.out.println("Du har feber.");
        else
            System.out.println("Du har inte feber.");

        scanner.close();
    }
}
