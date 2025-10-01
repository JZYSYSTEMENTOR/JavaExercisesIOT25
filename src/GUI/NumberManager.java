package GUI;

import java.util.ArrayList;

// Class to handle the logic (adding, removing, storing numbers)
class NumberManager {
    ArrayList<Integer> numbers;

    // Constructor
    public NumberManager() {
        numbers = new ArrayList<>();
    }

    // Method for adding numbers
    public void addNumber(int number) {
        numbers.add(number);
    }

    // Method for removing numbers
    public void removeNumber(int index) {
        // index is not negative & is not bigger than the total elements that stored in the list
        if (index >= 0 && index < numbers.size()) {
            numbers.remove(index);
        }
    }
}

