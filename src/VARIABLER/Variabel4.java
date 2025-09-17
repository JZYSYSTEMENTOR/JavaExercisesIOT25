package VARIABLER;
// Skapa en applikation där användaren matar in för och efternamn.
// a. Skriv ut Skriv in ditt förnamn: . Ta emot värdet i en variabel
// b. Låt markören vänta på din inmatning på samma rad.
// c. Gör på samma sätt med efternamnet.
// d. Skriv sedan ut namnen i omvänd ordning.
// e. Se till att resultatet ser ut så här.
import java.util.Scanner;

public class Variabel4 {
    // 4. För och efternamn
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Skriv in ditt förnamn: ");
        String surname = scanner.nextLine(); // reads the next input

        System.out.println("Skriv in ditt efternamn: ");
        String lastName = scanner.nextLine(); 

        System.out.printf("Du heter %s, %s%n", lastName, surname);

        scanner.close();
    }
}
