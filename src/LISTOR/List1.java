package LISTOR;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Skapa ett program där användaren får upp fyra frågor om att mata in ett tal. 
// Spara alla talen i en lista. 
// Loopa igenom listan och presentera innehåller i konsolen.

public class List1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Integer> numberList = new ArrayList<>();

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

        scanner.close();
    }
}
