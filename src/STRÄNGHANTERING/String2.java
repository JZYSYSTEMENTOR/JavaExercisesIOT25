package STRÄNGHANTERING;

import java.util.Scanner;
// Skapa ett program där du får skriva in två namn, 
// jämför sedan bägge namnen med metoden equals för att se om de bägge namnen överensstämmer.

public class String2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Vänligen skriva in ett namn: ");
        String namn1 = scanner.nextLine();

        System.out.println("Vänligen skriva in ett annat namn: ");
        String namn2 = scanner.nextLine();

        //if (namn1.equalsIgnoreCase(namn2))
        if (namn1.equals(namn2))
            System.out.println("Samma namn");
        else
            System.out.println("Olika namn");
        
        scanner.close();
    }
}
