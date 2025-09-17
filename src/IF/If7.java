package IF;
import java.util.Scanner;

public class If7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Det landet du bor: ");

        String land = scanner.next();

        if (land.equalsIgnoreCase("Sverige") || land.equalsIgnoreCase("Danmark") || land.equalsIgnoreCase("Norge"))
            System.out.println("Du bor i Skandinavien.");
        else
            System.out.println("Du bor inte i Skandinavien.");

        scanner.close();
       /*  Scanner scanner = new Scanner(System.in);

        Set<String> skandinavien = Set.of("sverige", "danmark", "norge");

        System.out.print("Det landet du bor: ");
        String land = scanner.nextLine().trim().toLowerCase();

        if (skandinavien.contains(land)) {
            System.out.println("Du bor i Skandinavien.");
        } else {
            System.out.println("Du bor inte i Skandinavien.");
        }

        scanner.close(); */        
    }
}
