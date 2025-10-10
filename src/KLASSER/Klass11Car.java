package KLASSER;

// Skapa en klass som heter Car, vad kan en car tänkas ha? En Engine kanske, Wheel, Window?
// Skapa nya klasser och koppla ihop med composition.

public class Klass11Car {

    private Klass11Engine engine;
    private Klass11Wheel[] wheels;
    private Klass11Window[] windows;

    public Klass11Car(Klass11Engine engine, Klass11Wheel[] wheels, Klass11Window[] windows) {
        this.engine = engine;
        this.wheels = wheels;
        this.windows = windows;
    }

    public void startCar() {
        engine.showHorsePower();
        for (Klass11Wheel wheel : wheels) {
            wheel.rotate();
        }
        System.out.println("Car is ready to go!");
    }

    public void openWindows() {
        for (Klass11Window window : windows) {
            System.out.println(window.closeWindow());
        }
    }
}
