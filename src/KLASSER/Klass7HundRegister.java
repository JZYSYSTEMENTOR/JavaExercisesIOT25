package KLASSER;

import java.util.ArrayList;
import java.util.Scanner;

public class Klass7HundRegister {
    private static ArrayList<Klass7Hund> hundLista = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    private boolean igang = true;
    private int val;
    // Startmenyn
    public void startMenu() {

        do {
            System.out.println("Välj ett av alternativen nedan");
            System.out.println("1: registrera en hund");
            System.out.println("2: lista ut hundar efter svanslängd");
            System.out.println("3: ta bort en hund från lista");
            System.out.println("4: avsluta program");
            val = scanner.nextInt();

            switch(val) {
                case 1 -> registreaHundar();
                case 2 -> listaHundar();
                case 3 -> taBortHundar();
                case 4 -> {
                    System.out.println("Programmet avlustas");
                    igang = false;
                }
                default -> System.out.println("Vänligen välj ett nummer mellan 1 - 4");
            }   

        } while (igang);
    }

    private static void registreaHundar() {
        System.out.println("Vänligen ange följande: ");
        System.out.println("Namn:");
        String namn = scanner.next();

        System.out.print("Ras: ");
        String ras = scanner.next();

        System.out.print("Ålder: ");
        int alder = scanner.nextInt();
        // rensa radbrytning
        scanner.nextLine();

        System.out.print("Vikt(kg): ");
        int vikt = scanner.nextInt();

        Klass7Hund hund = new Klass7Hund(namn, ras, alder, vikt);
        hundLista.add(hund);
        System.out.println(hund.getNamn() + "is added to the list");
    }

    private static void listaHundar() {
        System.out.print("Vänligen ange den minsta svanslängd: ");
        double svanslangd = scanner.nextDouble();
        scanner.nextLine();
        
        for (Klass7Hund hund : hundLista) {
            if (hund.getSvanslangd() >= svanslangd) {
                System.out.println(hund.toString());
            }
        }
    }

    private static void taBortHundar() {

        System.out.println("Hundar som finns:");
        for (int i = 0; i < hundLista.size(); i++) {
            System.out.println((i + 1) + ": " + hundLista.get(i).toString());
        }

        System.out.print("Ange numret på hunden du vill ta bort: ");

        int index = scanner.nextInt();
        scanner.nextLine(); // Rensa radbrytning

        if (index <= 0 || index > hundLista.size()) {
            System.out.println("Numret är ogiltigt. Ingen hund togs bort.");
        } 
        else {
            Klass7Hund borttagenHund = hundLista.remove(index - 1);
            System.out.println(borttagenHund.getNamn() + " har tagits bort.");
        }
    }
}
