package LISTOR;

import java.util.ArrayList;
import java.util.Arrays;

public class ForEachLoop {
    public static void main(String[] args) {
        // String[] players = {"Alice", "Beatrice", "Celia"};

        // for(String player : players) {
        //     System.out.println(player);
        // }

        ArrayList<String> players = new ArrayList<>(Arrays.asList(" Alice", " Beatrice", " Celia"));
        for (String player : players) {
            System.out.println(player);
        }
    }
}
