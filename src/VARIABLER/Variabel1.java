package VARIABLER;

public class Variabel1 {
    public static void main (String[] args) {

    // Primitive data types:
    // boolean, byte, char, short, int, long, float, and double
    // all are fixed-size values
    
    // int age = 25; // whole number
    double piDouble = 3.1415926535; // 64 bit/8 bytes
    float piFloat = 3.1415926535f; // 32 bit/4 bytes, less precise always contains the 'f' in the end of the value
    System.out.println(piDouble);
    System.out.println(piFloat);

    boolean button = true; // only true or false
    char symbol = 'A'; // single 16 bit/2 byte unicode character

    byte smallNumber = 120; // from -128 to 127
    short shortNumber = 32000; // from -32768 to 32767
    long bigNumber = 123456789L; // from -9223372036854775808 to 9223372036854775807

    }
}