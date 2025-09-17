package VARIABLER;
// Mata in två tal och returnera medelvärde, summa och differens mellan dessa tal
// a. Skriv in Mata in tal 1:. Ta emot i en variabel
// b. Skriv Mata in tal 2: . Ta emot i en variabel
// c. Räkna ut medelvärde, summa och differens mellan dessa två tal
// d. Skriv ut de beräknade värdena på skärmen
import java.util.Scanner;

public class Variabel7 {
    // 7. Beräkningar
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Mata in tal 1: ");
        int tal1 = scanner.nextInt();

        System.out.println("Mata in tal 2: ");
        int tal2 = scanner.nextInt();

        double summa = (double)tal1 + (double)tal2;
        double medelVarde = summa / 2;
        int differens = tal1 - tal2;

        System.out.printf("summa: %.2f\ndifferens: %d\nmedelvärde: %.2f ", summa, differens, medelVarde);

        scanner.close();
    }
}
