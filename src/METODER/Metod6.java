package METODER;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Skapa en metod som heter addNumberAndStore, metoden ska ta emot en variabel och lagra den i en array.
// Gör så att användaren kan lägga till flera nummer och skriv ut sedan ut innehållet i listan.
// Skapa ett program som innehåller följande funktioner:
// 1 -> addera ett nytt tal
// 2 -> uppdatera tal
// 3 -> Ta bort tal
// 4 -> Lista alla tal
// 5 -> Avlusta program
// 1, 4, 5 är obligatorisk
// Alternativ  2 "uppdatera tal" och  3 "Ta bort tal" är extra

public class Metod6 {
    public static void main(String[] args) {

        addNumberAndStore(1);
        addNumberAndStore(2);
        addNumberAndStore(6);

        System.out.println(numbers);
        // numberMenu();
    }
    // static betyder att variabelt tillhör klassen, andra metoder i klassen kan direkt utnyttja det.
    static ArrayList<Integer> numbers = new ArrayList<>();
    
    public static void addNumberAndStore (int number) {
        numbers.add(number);
    }  

    // public static void numberMenu() {
    //     Scanner scanner = new Scanner(System.in);

    //     int answer;

    //     while(true) {
    //         System.out.println("""
    //                 \n1. add new number
    //                 2. List all numbers
    //                 3. close the program\n
    //                 """);

    //         answer = scanner.nextInt();

    //         if (answer == 1) {
    //             System.out.println("\nPlease enter your number: \n");
    //             int inputNumber = scanner.nextInt();

    //             addNumberAndStore(inputNumber);
    //         }

    //         else if (answer == 2) {
    //             System.out.println("\nHere are all the numbers: \n");
    //             for (int num : numbers) {
    //                 System.out.println(num);
    //             }
    //         }

    //         else if (answer == 3) {
    //             scanner.close();
    //             break;
    //         }

    //         else {
    //             System.out.println("\nPlease choose between 1 or 2");
    //         }

    //     }
    // }


    // static int[] numbers;   // array to store numbers
    // static int index = 0;   // keeps track of next free slot

    // // Method to add number to the array
    // public static void addNumberAndStore(int number) {
    //     numbers[index] = number;
    //     index++;
    // }

    // public static void main(String[] args) {
    //     Scanner scanner = new Scanner(System.in);

    //     System.out.print("Hur många nummer vill du mata in? ");
    //     int arraySize = scanner.nextInt();

    //     numbers = new int[arraySize]; // create array with user-defined size

    //     // Loop to get numbers from user
    //     for (int i = 0; i < arraySize; i++) {
    //         System.out.print("Skriv in nummer " + (i + 1) + ": ");
    //         int input = scanner.nextInt();
    //         addNumberAndStore(input);
    //     }

    //     // Print the array contents
    //     System.out.println("\nDu skrev in följande nummer:");
    //     for (int num : numbers) {
    //         System.out.println(num);
    //     }

    //     scanner.close();
    // }
}
