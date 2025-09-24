package LISTOR;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
// Skapa en array med heltal, int. Gör en loop och räkna ihop summan på alla tal i arrayen
public class List5 {
    public static void main(String[] args) {
        // List<Integer> helTal = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10));
        int[] helTal = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int summa = 0;

        for (int i : helTal) {
            summa = summa + i;
        }

        System.out.printf("Summan är %d", summa);
        // List<String> stringList = new ArrayList<>(Arrays.asList("One", "Two"));
        // System.out.println(stringList.get(1));
    }
}
