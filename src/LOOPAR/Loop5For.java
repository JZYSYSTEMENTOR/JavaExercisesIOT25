package LOOPAR;

import java.util.Scanner;
// Skapa ett program där användaren får mata in ett tal. Låt sedan programmet skriva ut
// alla siffror som är mindre än det inmatade talet men större än 0. Lös detta med en loop.
public class Loop5For {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Vänligen mata in ett tal: ");

        int tal = scanner.nextInt() - 1;
        System.out.println("");
        
        for (int i = 0; tal > i; tal-- ) {
            System.out.println(tal);
        }

        scanner.close();
    }
}
