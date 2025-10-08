package LEKTION7_EXEMPEL;

public class Exempel1ShowValidState {
    public static void main(String[] args) {
        // Person person1 = new Person("Zen", -1);
        Person person1 = new Person("Anna", 10);
        person1.age = -5;  // ogiltigt!


        System.out.println(person1.age);
    }
}
