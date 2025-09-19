package LOOPAR;
import java.util.Random;
import java.util.Scanner;

public class Loop6While {
    public static void main(String[] args) {
        
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        String answer = "Y"; // start with Y to roll at least once
        int dice1 = 0;
        int dice2 = 0;

        while (answer.equalsIgnoreCase("Y") 
            || answer.equalsIgnoreCase("YES")) {
            // Roll two dice (values 1–6)
            dice1 = random.nextInt(1,7);
            dice2 = random.nextInt(1,7);

            System.out.println("The values are....");
            System.out.printf("%d \n%d\n", dice1, dice2);

            // Ask user if they want to roll again
            System.out.println("\nRoll the dices again? (Y/YES to continue)");
            answer = scanner.next();
        }

        System.out.println("The game is ended!");
        scanner.close();
    }
}
