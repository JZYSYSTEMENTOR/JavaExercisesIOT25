package VARIABLER;
// Skapa en applikation där användaren matar in två tal
// a. Skriv in Mata in tal 1:
// b. Ta emot detta tal i en variabel
// c. Skriv in Mata in tal 2:
// d. Ta emot värdet på detta tal
// e. Skriv ut på skärmen - Summan av tal 1 och tal 2 är: summan
import java.util.Scanner;

public class Variabel5 {
    // 5. Inmatning och summa
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Mata in tal 1: ");
        int tal1 = scanner.nextInt();

        System.out.println("Mata in tal 2");
        int tal2 = scanner.nextInt();

        int summa = tal1 + tal2;

        System.out.printf("Summan av tal 1 och tal 2 är: %d.", summa);

        scanner.close();       
    }
}
