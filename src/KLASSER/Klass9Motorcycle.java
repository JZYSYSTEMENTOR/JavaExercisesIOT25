package KLASSER;

// Skapa en klass som heter Vehicle, klassen ska ha en metod som heter drive() 
// Skapa en ny klass som också är av typ vechicle, ex motorcycle, car. Låt den klassen ärva Vehicle.
// Overrida metoden drive() från Vehicle och skriv ut din egen text i metoden.

public class Klass9Motorcycle extends Klass9Vehicle {

    @Override
    public String Drive() {
        return "You are driving a motorcycle.";
    }
    //Method overloading
    public String Drive(int wheels) {
        return "You are driving a motorcycle with " + wheels + " wheels.";
    }

    public String Drive(double wheels) {
        return "You are driving a motorcycle with " + wheels + " wheels.";
    }
}
