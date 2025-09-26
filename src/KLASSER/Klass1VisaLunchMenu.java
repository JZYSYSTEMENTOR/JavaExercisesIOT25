package KLASSER;
// Skapa en klass Matratt
// den ska ha ett namn, pris, typ, antal kalorier
// Typ kan man tänka sig Vegetarisk, Vegansk, Kött
// Skapa upp några från main och lägg i en List.
// Skriv ut en dagens lunchmeny!
// Tips, tänk Listor och exemplet HockeyPlayer vi hade.
import java.util.ArrayList;
import java.util.List;
// betonar klasser
public class Klass1VisaLunchMenu {
    public static void main(String[] args) {
        
        Klass1LunchMenu.visaLunchMenu();

        // Detta kan göras direkt efter steg 1, med hjälp av default constructor
        // Skapa några maträtter
        // Fungera ej -> Klass1Matratt m1 = new Klass1Matratt("namn", 89.5, "Kött", 750); 
        // Klass1Matratt m1 = new Klass1Matratt();
        // m1.namn = "Spaghetti Bolognese";
        // m1.pris = 89.50;
        // m1.typ = "Kött";
        // m1.kalorier = 750;
        
        // Klass1Matratt m2 = new Klass1Matratt();
        // m2.namn = "Grönsakswok";
        // m2.pris = 79.00;
        // m2.typ = "Vegetarisk";
        // m2.kalorier = 450;
        
        // Klass1Matratt m3 = new Klass1Matratt();
        // m3.namn = "Falafel med hummus";
        // m3.pris = 85.00;
        // m3.typ = "Vegansk";
        // m3.kalorier = 520;
        
        // // Lägg maträtter i en lista
        // ArrayList<Klass1Matratt> lunchmeny = new ArrayList<>();
        // lunchmeny.add(m1);
        // lunchmeny.add(m2);
        // lunchmeny.add(m3);
        
        // // Skriv ut dagens lunchmeny
        // System.out.println("=== Dagens Lunchmeny ===");
        // for (Klass1Matratt Klass1Matratt : lunchmeny) {
        //     System.out.println(Klass1Matratt.namn + " (" + Klass1Matratt.typ + ")");
        //     System.out.println("Pris: " + Klass1Matratt.pris + " kr");
        //     System.out.println("Kalorier: " + Klass1Matratt.kalorier + " kcal");
        //     System.out.println("-------------------------");
        // }
        
        // 3. skapa objekt
        // efter skapandet av en constructor kan ett obejkt initieras direkt med ett steg

        // Klass1Matratt salad1 =  new Klass1Matratt("Sallad, Broccoli och Edamame Bowl", 80, "Vegetarisk", 631);
        // Klass1Matratt pommes1 =  new Klass1Matratt("Pommes Frites M", 31, "Vegansk", 327);
        // Klass1Matratt cheeseburgare1 =  new Klass1Matratt("Cheeseburgare", 17, "Kött", 308);

        // // // 4. Placera objekt i ArrayList
        // ArrayList<Klass1Matratt> meny = new ArrayList<>();
        // meny.add(salad1);
        // meny.add(pommes1);
        // meny.add(cheeseburgare1);

        // // // // 5. Skriva ut dagens lunchmeny
        // System.out.println("Dagens lunchmeny:");

        // for(Klass1Matratt m : meny) {
        //     System.out.println(m);
        // }
    }

}
