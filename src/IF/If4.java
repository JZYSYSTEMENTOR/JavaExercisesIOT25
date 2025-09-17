package IF;
import java.util.Scanner;

public class If4 {
    public static void main(String[] args) {
/*         Scanner scanner = new Scanner(System.in);

        System.out.println("Din ålder: ");

        int age = scanner.nextInt();

        if (age >= 65)
            System.out.println("Du är en pensionär.");
        if (age >= 18)
            System.out.println("Du är myndig.");
        else   
            System.out.println("Du är inte än myndig.");

        scanner.close(); */

        Scanner scanner = new Scanner(System.in);

        System.out.println("Din ålder: ");

        if (scanner.hasNextInt()) {

            int age = scanner.nextInt();

            if (age >= 65)
            System.out.println("Du är en pensionär.");

            if (age >= 18)
            System.out.println("Du är myndig.");

            else
            System.out.println("Du är inte än myndig.");
        } 
        else {
            System.out.println("Du ska mata in en giltig ålder.");
        }

        scanner.close();
    }
}
