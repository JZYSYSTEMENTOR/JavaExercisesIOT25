package METODER;

// Skapa ett program med en ny metod. Döp metoden till printMessage(). Den skall returnera texten – ”Hello World!”.
public class Metod1 {
    public static void main(String[] args) {
        // String message = printMessage();
        System.out.println(printMessage());

    }

    // public -> tillgänglig överallt
    // private -> enbart tillgänglig i samma class, alltså den här filen
    // protected -> tillgänglig för andra filer i samma paket (package), samt andra underklasser/barnklasser (subclasses)
    // utan -> tillgänglig för andra filer i samma paket (package), men inte andra underklasser/barnklasser (subclasses)
    public static String printMessage() {
        return "Hello World!";
    }
}
