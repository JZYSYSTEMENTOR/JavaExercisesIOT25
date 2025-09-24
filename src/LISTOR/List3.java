package LISTOR;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
// Utöka uppgift 1 med en inledande fråga där användaren får ange hur många tal den
// vill mata in. Gör sedan samma sak för att ta fram det största talet.

public class List3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Integer> numberList = new ArrayList<>();

        System.out.println("Antal tal du vill mata in: ");
        int numberOfNumbers = scanner.nextInt();

        // String[] arbetsdagar = {"Måndag", "Tisdag", "Onsdag", "Torsdag", "Fredag"};

        for (int i = 1; i <= numberOfNumbers; i++) {
            System.out.printf("Vänligen mata in tal %d: ", i);
            int number = scanner.nextInt();   // Läs in talet
            numberList.add(number);             // Lägg till talet i listan
        }

        // Presentera innehållet från listan
        System.out.println("\nDu matade in följande tal:");
        for (int number : numberList) {
            System.out.println(number);
        }

        System.out.println("`\nDet största talet är: " + Collections.max(numberList));

        scanner.close();
    }
}