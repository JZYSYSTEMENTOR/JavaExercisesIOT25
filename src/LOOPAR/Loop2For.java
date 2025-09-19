package LOOPAR;

import java.util.Scanner;

// Skapa ett program där användaren får mata in två tal. Låt sedan programmet skriva ut alla
// tal som finns mellan dessa två tal på skärmen. Lös detta med en for-loop.
public class Loop2For {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Vänligen mata in första talet: ");
        int tal1 = scanner.nextInt();

        System.out.println("Vänligen mata in andra talet: ");
        int tal2 = scanner.nextInt();

        // Math.min returnerar det mindre värdet av två tal.
        int min = Math.min(tal1, tal2);
        int max = Math.max(tal1, tal2);

        System.out.println("min is " + min);
        System.out.println("max is " + max);
        System.out.println();
        
        for (int i = min + 1; i < max; i++)
            System.out.println(i);

        scanner.close();

        // if (tal1 > tal2) {
        //     for (int i = tal2 + 1; i < tal1; i++) {
        //         System.out.println(i);
        //     }
            
        // }
        // if (tal2 > tal1) {
        //     for (int i = tal1 + 1; i < tal2; i++) {
        //         System.out.println(i);
        //     }
        // }

        // scanner.close();    
    }
}
