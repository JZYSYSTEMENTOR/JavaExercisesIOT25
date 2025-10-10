package KLASSER;
// Skapa en parent-class som heter Animal, eller något annat som till exempel Fruit, 
// någon basklass / parent-klassen som kan överföras till andra typer som är av typ Animal, Fruit.
// I parent-klassen lägg till instansvariabler och metoder som är vanliga för ex Animal eller Fruit.
// Skapa en child-klass typ Dog, eller Apple och låt den ärva parent-klassen.

// Child class
public class Klass8Cat extends Klass8Animal{

    private String breed;
    // constructor
    public Klass8Cat (String name, String sex, int age, String breed) {
        // super() används för att anropa constructor från parent-class (super class)
        super(name, "Cat", sex, age);
        this.breed = breed;
    }

    public Klass8Cat (String breed) {
        // super() används för att anropa constructor från parent-class (super class)
        // super(name, "Cat", sex, age);
        this.breed = breed;
    }
    
    public String meow() {
        return name + " is mewoing.";
    }

    @Override
    public String toString() {
        return String.format("This animal is called %s. It is a %s. It is %d years old. The breed is %s.", name, sex, age, breed).trim();
    }
}
