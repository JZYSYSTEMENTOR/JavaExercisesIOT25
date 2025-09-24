package METODER;

import java.util.Scanner;

// Skapa ett program där användaren får en fråga om att mata in sin ålder. 
// Skapa en metod som tar emot det inmatade värdet och kontrollerar om användaren är myndig dvs över 18 år. 
// Metoden returnerar sant eller falskt. 
// Anropa metoden och skriv ut på skärmen om användaren är myndig eller ej.
public class Metod4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter your age: ");
        int age = scanner.nextInt();

        System.out.println("Whether your are a adult: " + isAdult(age));

        scanner.close();
    }

    public static boolean isAdult (int age) {
        boolean isAdult = false;
        if (age >= 18)
            isAdult = true;
        return isAdult;
    }
}
