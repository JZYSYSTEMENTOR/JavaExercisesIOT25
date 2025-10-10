package KLASSER;

public class Klass11Wheel {
    private int size;

    public Klass11Wheel(int size) {
        this.size = size;
    }

    public String rotate() {
        return String.format("Wheel of size %s mm is rotating.", size);
    }
}
