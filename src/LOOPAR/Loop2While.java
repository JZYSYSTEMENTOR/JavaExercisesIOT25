package LOOPAR;
import java.util.Scanner;
// Skapa ett program där användaren får mata in två tal. Låt sedan programmet skriva ut alla
// tal som finns mellan dessa två tal på skärmen. Lös detta med en for-loop.
public class Loop2While {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Mata in tal 1: ");
        int tal1 = scanner.nextInt(); 

        System.out.println("Mata in tal 2:");
        int tal2 = scanner.nextInt();

        int min = Math.min(tal1, tal2);
        int max = Math.max(tal1, tal2);

        System.out.println();

        int i = min + 1;
        while (i < max) {
            System.out.println(i);
            i++;
        }

        scanner.close();
    }
}