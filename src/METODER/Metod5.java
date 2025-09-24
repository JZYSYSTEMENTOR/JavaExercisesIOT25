package METODER;
// Skapa en metod som du döper till hittaLangstaOrdet. 
// Metoden skall ta som inparameter en array med strängar. 
// Metoden skall loopa igenom arrayen och returnera det längsta ordet.
public class Metod5 {
    public static void main(String[] args) {
        String[] numberList = {"One", "Two", "Three", "Four", "This is the longest"};

        System.out.println(hittaLangstaOrdet(numberList));

    }

    public static String hittaLangstaOrdet (String[] inputArray) {
        if (inputArray.length == 0)
            return "Your array is empty";

        String langstaOrdet = inputArray[0];

        for (String word : inputArray)
            if (word.length() > langstaOrdet.length())
                langstaOrdet = word;

        return langstaOrdet;
    }
}
