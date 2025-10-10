package KLASSER;

public class Klass11Engine {
    private int horsePower = 0;

    public Klass11Engine(int horsePower) {
        setHorsePower(horsePower);
    }

    public String showHorsePower() {
        return String.format("Engine starts with %s HP.", horsePower);
    }

    public void setHorsePower(int horsePower) {
        if(horsePower <= 0 || horsePower >= 1300) {
            throw new IllegalArgumentException("The horse power is invalid!");
        }
        this.horsePower = horsePower;
    }
}
