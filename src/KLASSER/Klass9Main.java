package KLASSER;
// Skapa en klass som heter Vehicle, klassen ska ha en metod som heter drive() 
// Skapa en ny klass som också är av typ vechicle, ex motorcycle, car. Låt den klassen ärva Vehicle.
// Overrida metoden drive() från Vehicle och skriv ut din egen text i metoden.
public class Klass9Main {
    public static void main(String[] args) {

        // Klass9Vehicle vehicle = new Klass9Vehicle();
        // System.out.println(vehicle.Drive());

        Klass9Motorcycle motorcycle = new Klass9Motorcycle();

        System.out.println();
        System.out.println(motorcycle.Drive());
        System.out.println();
        System.out.println(motorcycle.Drive(4));
        System.out.println();
        System.out.println(motorcycle.Drive(0.5));
    }
}
