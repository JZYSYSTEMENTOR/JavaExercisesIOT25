package IF;
import java.util.Scanner;

public class If9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ange ett belopp som ska betalas: ");
        int belopp = scanner.nextInt();

        // 500-lappar
        if (belopp >= 500) {
            int antal = belopp / 500;
            System.out.println(antal + " st 500-lappar");
            belopp = belopp % 500;
        }

        // 200-lappar
        if (belopp >= 200) {
            int antal = belopp / 200;
            System.out.println(antal + " st 200-lappar");
            belopp = belopp % 200;
        }

        // 100-lappar
        if (belopp >= 100) {
            int antal = belopp / 100;
            System.out.println(antal + " st 100-lappar");
            belopp = belopp % 100;
        }

        // 50-lappar
        if (belopp >= 50) {
            int antal = belopp / 50;
            System.out.println(antal + " st 50-lappar");
            belopp = belopp % 50;
        }

        // 20-lappar
        if (belopp >= 20) {
            int antal = belopp / 20;
            System.out.println(antal + " st 20-lappar");
            belopp = belopp % 20;
        }

        // 10-kronor
        if (belopp >= 10) {
            int antal = belopp / 10;
            System.out.println(antal + " st 10-kronor");
            belopp = belopp % 10;
        }

        // 5-kronor
        if (belopp >= 5) {
            int antal = belopp / 5;
            System.out.println(antal + " st 5-kronor");
            belopp = belopp % 5;
        }

        // 2-kronor
        if (belopp >= 2) {
            int antal = belopp / 2;
            System.out.println(antal + " st 2-kronor");
            belopp = belopp % 2;
        }

        // 1-kronor
        if (belopp >= 1) {
            System.out.println(belopp + " st 1-kronor");
        }

        scanner.close();
    }
}
