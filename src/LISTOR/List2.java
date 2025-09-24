package LISTOR;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

// Skapa ett program där användaren får upp fyra frågor om att mata in ett tal. 
// Spara alla talen i en lista. Loopa igenom listan och ta fram det tal som är störst. 
// Skriv tillbaka resultatet på skärmen för användaren

public class List2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Integer> numberList = new ArrayList<>();
        
        for (int i = 1; i <= 4; i++) {
            System.out.printf("Vänligen mata in tal %d: ", i);
            int number = scanner.nextInt();   // Läs in talet
            numberList.add(number);             // Lägg till talet i listan
        }

        // Presentera innehållet från listan
        System.out.println("\nDu matade in följande tal:");
        for (int number : numberList) {
            System.out.println(number);
        }

        // Collections.max -> ta fram största talet i en arrayList
        System.out.println("`\nDet största talet är: " + Collections.max(numberList));

        scanner.close();
    }
}