package IF;

import java.util.Scanner;

public class If1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Mata in ett tal:"); 

        int tal = scanner.nextInt();

        if (tal > 10) 
            System.out.println("Talet är större än 10.");
        else if (tal < 10)
            System.out.println("Talet är mindre än 10.");
        else
            System.out.println("Talet är 10.");

        scanner.close();
    }
}
