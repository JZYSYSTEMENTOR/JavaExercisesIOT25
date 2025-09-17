package VARIABLER;
// Skapa ett program där användaren matar in ett antal minuter(minst 60 minuter).
// Programmet omvandlar sedan detta till timmar och minuter.
// a. Skriv in ”Mata in antal minuter:”
// b. Ta emot detta tal
// c. Räkna om detta till antal timmar och minuter
// d. Skriv ut på skärmen- Detta är .. timmar och ... minuter
import java.util.Scanner;

public class Variabel9 {
    // 9. Timmar/minuter (SVÅRARE)
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Mata in antal minuter: ");
        int minuter = scanner.nextInt();

        int timmar = minuter / 60;
        int minuterKvar = minuter % 60;

        System.out.printf("Detta är %d timmar och %d minuter.", timmar, minuterKvar);

        scanner.close();
    }
}
