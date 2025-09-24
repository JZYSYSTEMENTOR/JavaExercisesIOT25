package STRÄNGHANTERING;

public class StringSeveralLine {
    public static void main(String[] args) {

        System.out.println("This " +
            "is " +
            "in " +
            "one"+
            "line"
        );

        System.out.println("\nThis is line one + string1.\n"
            + "This is line two.\n"
            + "This is line three."
        );


        System.out.println("""
            \nThis is line one.
            This is line two.
            This is line three.
            """
        );

    }
}
