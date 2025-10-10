package KLASSER;

// Skapa ett nytt projekt med en klass Vehicle. Skapa en konstruktor som har två parametrar
// String type och en int amountOfWheels.
// Skapa en ny metod i Vehicle som heter displayAmountOfWheels. Den skriver ut type + amountOfWheels.
// Låt en subklass ärva från Vehicle och anropa metoden displayAmountOfWheels utan att overrida den.

public class Klass10Main {
    public static void main(String[] args) {
        
        Klass10Vehicle car = new Klass10Vehicle("Volvo", 4);

        System.out.println();
        System.out.println(car.displayAmountOfWheels());
    }
}
