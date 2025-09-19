package STRÄNGHANTERING;

import java.util.Scanner;
// Be användaren mata in 3 strängar. Addera ihop strängarna och skriv ut alla tre strängarna på skärmen
public class String1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\nVänligen mata in första strängen: ");
        String string1 = scanner.nextLine();

        System.out.println("\nVänligen mata in adnra strängen: ");
        String string2 = scanner.nextLine();

        System.out.println("\nVänligen mata in tredje strängen: ");
        String string3 = scanner.nextLine();        

        System.out.printf("\n" + string1 + " " + string2 + " " + string3);
        System.out.printf("\n%s %s %s", string1, string2, string3);

        scanner.close();
    }
}
