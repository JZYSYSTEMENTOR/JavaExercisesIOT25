package STRÄNGHANTERING;
// a) Du har strängen string namn="kurt andersson"; 
// Skriv kod så att förnamnet i variabeln namn börjar med stora bokstäver. 
// b) Skriv kod så att förnamn + efternamn i variablen namn börjar med stora bokstäver. 
// Resultatet skall bli så här "Kurt Andersson" 
public class String4 {
    public static void main(String[] args) {

        String name = "kurt andersson";
        
        int spaceInName = name.indexOf(" ");
        System.out.println("The space is in position: " + spaceInName);

        String firstName = name.substring(0, spaceInName);
        System.out.println("First name is: " + firstName);

        String lastName = name.substring(spaceInName + 1);
        System.out.println("Last name is: " + lastName);

        String firstNameCap = firstName.substring(0, 1).toUpperCase() + firstName.substring(1);
        System.out.println("first name with capital: " + firstNameCap);

        System.out.println();
        System.out.println(firstNameCap + " " + lastName);

        String lastNameCap = lastName.substring(0, 1).toUpperCase() + lastName.substring(1);
        System.out.println();
        System.out.println(firstNameCap + " " + lastNameCap);
    }    
}
