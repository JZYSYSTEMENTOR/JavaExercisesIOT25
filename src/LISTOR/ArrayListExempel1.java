package LISTOR;

import java.util.ArrayList;

public class ArrayListExempel1 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Alice");
        list.add("Beatrice");
        list.add("Celia");

        // System.out.println(list.get(0));
        // System.out.println(list.get(1));
        // System.out.println(list.get(2));
        // list.remove(0);

        // System.out.println(list.get(0));
        // System.out.println(list.get(1));
        // System.out.println(list.get(2));


        // list.remove(0); // remove by index, or remove through list.remove("Alice");
        // System.out.println(list.get(0));
        list.set(0, "Zen");
        System.out.println(list.get(0));

    }
}
