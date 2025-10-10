package KLASSER;
// Skapa en klass som heter Car, vad kan en car tänkas ha? En Engine kanske, Wheel, Window?
// Skapa nya klasser och koppla ihop med composition.
public class Klass11CarMain {
    public static void main(String[] args) {
        Klass11Engine engine = new Klass11Engine(600);

        Klass11Wheel[] wheels = {
            new Klass11Wheel(17),
            new Klass11Wheel(17),
            new Klass11Wheel(17),
            new Klass11Wheel(17)
        };

        Klass11Window[] windows = {
            new Klass11Window(false),
            new Klass11Window(false),
            new Klass11Window(true),
            new Klass11Window(true)
        };

        Klass11Car car = new Klass11Car(engine, wheels, windows);

        // car.startCar();
        car.openWindows();
    }
}

