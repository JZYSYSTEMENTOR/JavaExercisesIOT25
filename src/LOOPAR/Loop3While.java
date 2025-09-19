package LOOPAR;
import java.util.Scanner;
// Skapa ett program där användaren får mata in två tal.
// Skriv sedan till skärmen summan av de två talen.
// Skriv sedan en fråga- Vill du fortsätta(J/N)?.
// Svarar användaren J återupprepas punkt a-c
// Svarar användaren N avbryts programmet
public class Loop3While {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean program = true;
        while (program) {
            System.out.println("Mata in tal 1: ");
            int tal1 = scanner.nextInt(); 

            System.out.println("Mata in tal 2:");
            int tal2 = scanner.nextInt();

            int summa = tal1 + tal2;
            System.out.println("Summan av ovanstående två tal är: " + summa);

            System.out.println("Vill du fortsätta (J/N)?");
            String svar = scanner.next();

            if (svar.equalsIgnoreCase("N")) 
                program = false; // break on next loop check
            
            else if (!svar.equalsIgnoreCase("J")) 
                System.out.println("Ogiltigt svar. Skriv J för ja eller N för nej.");
            
            // If svar is "J", the loop just continues
        }

        scanner.close();
    }
}
