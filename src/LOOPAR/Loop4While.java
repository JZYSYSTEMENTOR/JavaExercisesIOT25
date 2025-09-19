package LOOPAR;
import java.util.Scanner;
// Be användaren mata in ett tal. Spara värdet i en variabel. Upprepa detta 10 gånger. 
// För varje gång lägg till det inmatade värdet till variabelns värde. När det är klart skriv ut-
// Summan av det du matat in är: summan.
public class Loop4While {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Vänligen mata in ett tal: ");

        int tal = scanner.nextInt();
        int summa = 0;

        int i = 0;
        // upprepa detta 10 gånger
        while (i <= 10) {
            summa = tal + summa;
            i++;
        }

        System.out.printf("Summan av det du matat in är: %d", summa);
        scanner.close();
    }
}
