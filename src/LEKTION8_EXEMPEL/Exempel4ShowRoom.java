package LEKTION8_EXEMPEL;


// 1. Skapa en superklass heter Room, den har rumnummer, våning, antalLampor
//    Den har också en metod decribe() som beskriver rummet med hjälp av de ovanstående informationer
// 2. Skapa en subklass heter Washroom, den innehåller två extra saker, toalettstol och tvättställ
//    Override decribe() så att metoden beskriver rummet även med de två extra informationer

// Utmaning 1:
// 3. Skapa en subklass heter Office, i klassen finns det metoder för att lägga till 
// och visa vilka medarbetare som sitter i rummet
//   Override decribe() så att metoden beskriver rummet även med de extra informationer

// Utmaning 2:
// 4. Skapa en subklass heter Classroom, i klassen finns det metoder för att boka, avboka 
// och visa rummets status (huruvida bokat och av vem)
//   Override decribe() så att metoden beskriver rummet även med de extra informationer

public class Exempel4ShowRoom {
    public static void main(String[] args) {
        // Exempel4Room usualRoom = new Exempel4Room("C200", 2, 2, 2);

        // usualRoom.describe();

        // Exempel4Washroom washroom1 = new Exempel4Washroom("C203",2,3,4,2,2);

        // washroom1.describe();

        // Exempel4Office office1 = new Exempel4Office("C503", 5, 8, 10);

        // office1.addEmployee("Anna Andersson");
        // office1.addEmployee("Beatrice Bengtsson");

        // office1.describe();

        Exempel4Classroom Classroom1 = new Exempel4Classroom("C205", 2, 20, 10);

        Classroom1.describe();    
        System.out.println();
        Classroom1.bookRoom("Gunilla Ahrnfeldt");
   
        Classroom1.describe();   
        System.out.println();
        Classroom1.cancelBooking();
  
        Classroom1.describe();      
    }
}
