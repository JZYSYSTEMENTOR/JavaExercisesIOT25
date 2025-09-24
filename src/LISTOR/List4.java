package LISTOR;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
// Skapa en array med namn evenNumbers, be användaren mata in ett nummer 
// och ett annat nummer som är högre.
// Få fram alla nummer mellan dessa två nummer som användaren matade in.
// Lägg in alla nummer som är jämna dvs delbara med två i arrayen 
// och printa sedan ut den med en for each-loop.

// Övning i grupp
// 1. Gör om lösning med en arrayList
// Extra:
// 2. Lös problem om även tal2 är mindre än tal1
// 3. Felhantering om användare mata in annat än tal
public class List4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Vänligen mata in ett tal: ");
        int tal1 = scanner.nextInt();

        System.out.println("Vänligen mata in ett större tal: ");
        int tal2 = scanner.nextInt();    
        
        // räkna ut hur många tal finns emellan, används senare för array skapande
        int antal = 0;

        for (int i = tal1 + 1; i < tal2; i++) {
            if (i % 2 == 0) 
                antal++;
        }   

        // System.out.println(antal);

        int[] evenNumbers = new int[antal];

        // får fram jämmna tal och fyller i array
        int index = 0;

        for (int i = tal1 + 1; i < tal2; i++) {
            if (i % 2 == 0) {
                evenNumbers[index] = i;
                index++;
            }
        }

        // Skriv ut arrayen med en for-each loop
        System.out.printf("\nAlla jämna tal mellan %s och %s är:\n", tal1, tal2);
        for (int num : evenNumbers) {
            System.out.println(num);
        }

        scanner.close();
        // Scanner scanner = new Scanner(System.in);
        // List<Integer> evenNumbers = new ArrayList<>();

        // System.out.println("Vänligen mata in ett tal: ");
        // int tal1 = scanner.nextInt();

        // System.out.println("Vänligen mata in ett större tal: ");
        // int tal2 = scanner.nextInt();
        // // Få fram alla nummer mellan dessa två nummer som användaren matade in. 
        // System.out.println("\nAlla nummer mellan dessa två nummer: ");
        // for (int i = tal1 + 1; i < tal2; i++) {
        //     System.out.println(i);
        // }

        // // Lägg in alla nummer som är jämna dvs delbara med två i arrayen och printa sedan ut den med en foreach-loop. 
    
        // for (int i = tal1 + 1; i < tal2; i++) {
        //     if (i % 2 == 0)
        //         evenNumbers.add(i);
        // }

        // System.out.printf("\nAlla jämna tal mellan %s och %s är: \n", tal1, tal2);
        // for (int i : evenNumbers) {
        //     System.out.println(i);
        // }

        // scanner.close();
    }
}
