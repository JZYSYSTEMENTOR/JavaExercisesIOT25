package LISTOR;

public class ArrayExempel1 {
    public static void main(String[] args) {
        String[] players = {"Alice", "Beatrice", "Celia"}; // Kan ej ökas efter definitionen
        // 0 1 2
        players[1] = "Bea"; // innehållet kan ändras
        System.out.println(players[1]);
        
        System.out.println(players); // visa objektets hashkod, unikt ID för objektet iminnet
        
        for(int i = 0; i < players.length; i++)
            System.out.println(players[i]);

        // int[] numbers = new int[3];
        // numbers[2] = 1;
        // System.out.println(numbers[2]);
    }

}
