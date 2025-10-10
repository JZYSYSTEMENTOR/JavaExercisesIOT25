package KLASSER;
// Skapa en parent-class som heter Animal, eller något annat som till exempel Fruit, 
// någon basklass / parent-klassen som kan överföras till andra typer som är av typ Animal, Fruit.
// I parent-klassen lägg till instansvariabler och metoder som är vanliga för ex Animal eller Fruit.
// Skapa en child-klass typ Dog, eller Apple och låt den ärva parent-klassen.

// Parent class
public class Klass8Animal {

    String name;
    String species;
    String sex;
    int age;
    
    public Klass8Animal() {
        this.name = "Unknown";
        this.species = "Unknown";
        this.sex = "Unknown";
        this.age = 0;
    }  

    public Klass8Animal(String name, String species, String sex, int age) {
        this.name = name;
        this.species = species;
        this.sex = sex;
        this.age = age;
    } 

    public String eat() {
        return name + "is eating.";
    }

    public String sleep() {
        return name + "is sleeping.";
    }

    public String toString() {
        return String.format("This animal is called %s. It is a %s. It is %d years old.", name, sex, age);
    }

    // public String getName() {
    //     return name;
    // }
    
}
