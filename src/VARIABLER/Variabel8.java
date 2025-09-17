package VARIABLER;
// Be användaren mata in en summa. Lägg på 25% moms dvs summan gånger 0,25 och
// skriv på skärmen den nya summan med moms.
import java.util.Scanner;

public class Variabel8 {
    // 8 Mer beräkningar
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Mata in en summa: ");
        int summa = scanner.nextInt();

        double summaMedMoms = (double)summa * 1.25;
        
        System.out.printf("Summan med moms: %.2f.", summaMedMoms);

        scanner.close();
    }
}
