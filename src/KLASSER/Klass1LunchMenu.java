package KLASSER;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Klass1LunchMenu {

    public static void visaLunchMenu () {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Klass1Matratt> lunchMeny = new ArrayList<>();

        boolean isRunning = true;

        while (isRunning) {
            System.out.println("""
                \n=== Menu System ===
                Välj ett alternativ: 
                1. Lägg till en ny maträtt
                2. Lista alla maträtter
                3. Stäng program
                    """);

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } 
            // om inte input är ett nummer
            catch (NumberFormatException error) {
                System.out.println("Vänligen välja emllan 1, 2 eller 3");
                continue;
            }

            switch (choice) {
                case 1 -> addMatratt(scanner, lunchMeny);
                case 2 -> listMatratter(lunchMeny);
                case 3 -> {
                    System.out.println("Programmet avslutas");
                    isRunning = false;
                }
                // om input är ett nummer men inte mellan 1, 2, 3
                default -> System.out.println("Vänligen välja emllan 1, 2 eller 3");
            }
        }

        scanner.close();
    }

    // Metod används för att lägga till nya rätter
    private static void addMatratt(Scanner scanner, ArrayList<Klass1Matratt> lunchMeny) {
        System.out.print("Ange namn: ");
        String inputName = scanner.nextLine();

        System.out.print("Ange pris: ");
        double inputPrice = Double.parseDouble(scanner.nextLine());

        System.out.print("Ange typ (Kött/Vegetarisk/Vegansk): ");
        String inputType = scanner.nextLine();

        System.out.print("Ange antal kalorier: ");
        int inputCalories = Integer.parseInt(scanner.nextLine());

        Klass1Matratt nyMatratt = new Klass1Matratt(inputName, inputPrice, inputType, inputCalories);
        lunchMeny.add(nyMatratt);
        System.out.println("Maträtten har lagts till!");
    }

    // Metod används för att lista ut alla rätter
    private static void listMatratter(ArrayList<Klass1Matratt> lunchMeny) {
        if (lunchMeny.isEmpty()) {
            System.out.println("Inga maträtter finns i menyn.");
        } 
        else {
            System.out.println("\n=== Dagens Lunchmeny ===");
            for (Klass1Matratt dish : lunchMeny) {
                System.out.println(dish);
            }
        }
    }
}
