package IF;
import java.util.Scanner;

public class If5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Välj mellan vuxen, pensionär och student: ");

        String kategori = scanner.next().toLowerCase();
        // tried with pensionär casuing error due to ASCII
        if (kategori.equals("student") || kategori.equals("pensionar")) 
            System.out.println("Resan kostar 20 kr.");
        else if (kategori.equals("vuxen"))
            System.out.println("Resan kostar 30 kr.");
        else
            System.out.println("Välj mellan vuxen, pensionär och student: ");
        
        scanner.close();
    }
}