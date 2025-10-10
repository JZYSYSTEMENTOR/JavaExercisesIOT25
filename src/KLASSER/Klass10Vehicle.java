package KLASSER;

// Skapa ett nytt projekt med en klass Vehicle. Skapa en konstruktor som har två parametrar
// String type och en int amountOfWheels.
// Skapa en ny metod i Vehicle som heter displayAmountOfWheels. Den skriver ut type + amountOfWheels.
// Låt en subklass ärva från Vehicle och anropa metoden displayAmountOfWheels utan att overrida den.

public class Klass10Vehicle {
    String type;
    int amountOfWheels;

    public Klass10Vehicle(String type, int amountOfWheels) {
        this.type = type;
        this.amountOfWheels = amountOfWheels;
    }

    String displayAmountOfWheels() {
        return String.format("Vehicle %s has %d wheels.", type, amountOfWheels);
    }
}
