package VARIABLER;
// Skriv ett program som tar in ett födelseår från användaren.
// a. Ta emot födelseåret och räkna ut personens ålder
// b. Skriv på skärmen- Din ålder är : ålder
// c. Prova att sätta dagens datum i en variabel och utgå från årtalet i detta datum i din beräkning.
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Variabel6 {
    // 6. Ålder
/*     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ditt födelseår är: ");
        int birthYear = scanner.nextInt();

        int age = 2025 - birthYear;

        System.out.printf("Din ålder är: %d.", age);

    } */

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ditt födelsedag är (yyyymmdd): ");
        String birthDateInput = scanner.nextLine();

        // Define a formatter for the above pattern
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");

        // Parse the input to the LocalDate format
        LocalDate birthDate = LocalDate.parse(birthDateInput, formatter);

        // Receive today's date
        LocalDate today = LocalDate.now();
        
        // Calculate the age
        Period age = Period.between(birthDate, today);
        int years = age.getYears();

        System.out.printf("Din ålder är: %d.", years);

        scanner.close();
    }
}
