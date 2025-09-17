package IF;
import java.util.Scanner;

public class If2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Mata in hur många paket mjölk som finns kvar: ");

        int mjolkPaket = scanner.nextInt();

        if (mjolkPaket < 10)
            System.out.println("Beställ 30 paket.");
        // Alt Gr + <>\|
        else if (mjolkPaket > 10 && mjolkPaket < 20)
            System.out.println("Beställ 20 paket.");
        else
            System.out.println("Du behöver inte beställa någon mjölk.");

        scanner.close();

        // Camel Case: mjolkPaket, mittKlassrum, ettÄpple, minFavoritLåt
        // Pascal Case: MjolkPaket, MittKlassrum, EttÄpple, MinFavoritLåt
        // Snake Case: mjolk_paket, mitt_klassrum, ett_äpple, min_favorit_låt
        // Pascal + snake case: Mjolk_Paket
    }
}
