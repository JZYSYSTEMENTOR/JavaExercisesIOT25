package KLASSER;
// Skriv ett program som hanterar ett litet register över hundar som finns på en kennel. 
// För varje hund som registreras skall finnas namn, ras, ålder och vikt.

// Programmet skall vara kommandostyrt och fyra olika kommandon skall kunna ges:

// 1.Registrera. Användaren får frågor om namn, ras, ålder och vikt för hunden. 
// Ett hundobjekt skapas och läggs in i kennel-registret.

// 2.Lista. Användaren får en fråga om minsta svanslängd och 
// programmet skriver ut en lista på alla hundar hos kenneln som 
// har längre svanslängd än denna minsta angivna 
// (om man anger 0 så kommer alltså alla hundar att skrivas ut, 
// anger man 10 så skrivs bara de hundar
// vars svanslängd>=10 ut). Svanslängden för en hund kan räknas ut med den fiffiga
// formeln: svanslängden=åldern*vikten/10. Denna formel gäller för alla hundar UTOM
// taxar. En tax har alltid svanslängden 3.7. Vid utskriften skall alla hundens attribut samt
// svanslängden skrivas ut, t.ex. Fido Pudel 4 år 7 kg svans=2.8 eller Nisse Tax 6 år 8
// kg svans=3.7.

// 3.Ta bort. Användaren får en fråga efter namnet på hunden som skall tas bort. Hunden med
// det angivna namnet skall tas bort ur kennel-registret. Om det inte finns någon hund med
// det angivna namnet så skall programmet skriva ut Hund med det namnet fanns ej i
// registret annars skall det skrivas ut Hunden med det angivna namnet är borttagen. Ni
// behöver inte tänka på komplikationen att det kan fi nnas fl era hundar med samma namn.

// 4.Avsluta. Programmet avslutas.

// Samling kl.11.10 i klassrum
// Övning i grupp
// 1. Gör programmet fungerar som uppgiftbeskrivning
// Extra:
// 2. Felhantering för ogiltig input i menyn
// 3. Felhantering för ogiltig input vid borttagning
// 4. Tillämpa encapsulation i programmet
// 5. Säkerställ Valid States för ålder, ras och vikt
// 6. Alla andra förbättringar du kan komma på
public class Klass7VisaHundRegister {
    public static void main(String[] args) {
        Klass7HundRegister hundKennel = new Klass7HundRegister();
        hundKennel.startMenu();
    }
}
