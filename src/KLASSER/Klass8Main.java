package KLASSER;
// Skapa en parent-class som heter Animal, eller något annat som till exempel Fruit, någon basklass / parent-klassen som kan överföras till andra typer som är av typ Animal, Fruit.
// I parent-klassen lägg till instansvariabler och metoder som är vanliga för ex Animal eller Fruit.
// Skapa en child-klass typ Dog, eller Apple och låt den ärva parent-klassen.

// Övning 8

// 1. Gör övning Klass 8
// 2. Gör en till subklass heter Hund 
// och lägg till saker som du tycker är nödvändig
// 3. Lägg en metod i klass Hund som få ut namn och ras på hunden

public class Klass8Main {
    public static void main(String[] args) {
        // Klass8Animal animal1 = new Klass8Animal("Zen", "Homo sapiens", "Male", 32);

        // only the methods related to Klass8Animal will be shown

        // System.out.println(animal1);

        Klass8Cat cat1 = new Klass8Cat("Jojo", "Female", 10, "British shorthair");
        Klass8Cat cat2 = new Klass8Cat("British shorthair");
        // System.out.println(cat1.meow());
        System.out.println(cat1);
        // System.out.println(cat2.meow());
        System.out.println(cat2);
    }
}
