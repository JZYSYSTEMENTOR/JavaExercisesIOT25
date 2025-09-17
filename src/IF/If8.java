package IF;
import java.util.Scanner;

public class If8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ange en summa: ");
        int summa = scanner.nextInt();

        System.out.print("Har du rabatt? (Y/N): ");
        boolean harRabatt = scanner.next().trim().equalsIgnoreCase("Y");

        if (summa > 60 || (summa >= 50 && summa <= 60 && harRabatt)) {
            System.out.println("Du kan köpa ett meal med dryck.");
        } 
        
        else if (summa >= 15 && summa <= 25) {
            if (harRabatt) {
                System.out.println("Du kan köpa en liten hamburgare och en pommes frites.");
            } else {
                System.out.println("Du kan köpa en liten hamburgare.");
            }
        } 
        
        else if (summa > 25 && summa <= 50) {
            if (harRabatt) {
                System.out.println("Du kan köpa en stor hamburgare och pommes frites.");
            } else {
                System.out.println("Du kan köpa en stor hamburgare.");
            }
        } 
        
        else {
            System.out.println("Tyvärr, du har inte råd.");
        }

        scanner.close();
    }
}
