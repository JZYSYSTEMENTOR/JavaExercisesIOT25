package STRÄNGHANTERING;
import java.util.Scanner;

import METODER.Metod3;

public class StringExempel {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String namn1 = scanner.nextLine();
        // jämföra var variabel befinner sig i heap minnet
        String namn2 = "Zen";

        // hashCode -> var innehållet befinner sig i minnet´
        System.out.println(namn1.hashCode());
        System.out.println(namn2.hashCode());

        // identityHashCode -> var variabler befinner sig i minnet
        System.out.println(System.identityHashCode(namn1));
        System.out.println(System.identityHashCode(namn2));

        if(namn1 == namn2) {
            System.out.println("kommer ALDRIG kunna ske...");
        } 
        // jämföra huruvida innehållet av ett variabel stämmer med en annan
        if(namn1.equalsIgnoreCase("Zen")) {
            System.out.println("kommer kunna ske...");
        }

        scanner.close();
    }
}
