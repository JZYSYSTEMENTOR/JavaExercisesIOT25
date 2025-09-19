package LOOPAR;
import java.util.Scanner;
// Be användaren mata in ett tal. Spara värdet i en variabel. Upprepa detta 10 gånger. För
// varje gång lägg till det inmatade värdet till variabelns värde. När det är klart skriv ut-
// Summan av det du matat in är: summan.

public class Loop4For {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Vänligen mata in ett tal: ");

        int tal = scanner.nextInt();
        int summa = 0;
        // upprepa detta 10 gånger
        for (int i = 0; i <= 10; i++) {
            summa = summa + tal;
        }

        System.out.printf("Summan av det du matat in är: %d", summa);
        scanner.close();
    }
}
