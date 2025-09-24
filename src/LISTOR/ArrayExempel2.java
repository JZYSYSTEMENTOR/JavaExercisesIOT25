package LISTOR;

import java.util.ArrayList;
import java.util.List;

public class ArrayExempel2 {
    public static void main(String[] args) {
        // int[] talen = new talen[2];
        // int[] talen = {123, 456};
        // // ArrayList<int> talen = new ArrayList<>();
        // ArrayList<Integer> numbers = new ArrayList<>();

        // numbers.add(123);
        // numbers.add(456);

        // if(numbers.contains(456))
        //     System.out.println("Japp");

        ArrayList<String> namn = new ArrayList<>();

        namn.add("123");
        namn.add("Kalle");

        String leta = System.console().readLine();

        if(namn.contains(leta))
            System.out.println("Japp");
    }
}
