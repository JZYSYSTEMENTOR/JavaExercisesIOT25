package LOOPAR;

import java.util.Random;
import java.util.Scanner;

public class Loop6For {
    public static void main(String[] args) {
        System.out.println("Rolling the dices...");
        Random random = new Random();
        // a dice does not contain number 0
        int dice1 = 0;
        int dice2 = 0;

        System.out.printf("%d \n%d\n", dice1, dice2);
        System.out.println("\nRoll the dices again?");

        Scanner scanner = new Scanner(System.in);

        String answer = "Y";
        // for loop som körs tills man ange "break"
        for (;;) {
            if (answer.equalsIgnoreCase("Y") || answer.equalsIgnoreCase("YES") ) {
                System.out.println("The values are....");
                System.out.printf("%d \n%d\n", dice1, dice2);

                System.out.println("\nRoll the dices again?");

                dice1 = random.nextInt(1,7);
                dice2 = random.nextInt(1, 7);
                answer = scanner.next();                      
            }
            else {
                scanner.close();
                break;
                
            }
        }
            
        scanner.close();
    }
}
