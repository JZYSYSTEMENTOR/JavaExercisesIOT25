package METODER;

public class MetodExempel2 {
    public static void main(String[] args) {
        // MetodExempel2 t = new MetodExempel2();
        System.out.println(run());
    }

    private static int getSmallestNumber(int num1, int num2, int num3) {
        if (num1 < num2 && num1 < num3)
            return num1;
        if (num2 < num1 && num2 < num3)
            return num2;
        return num3;
    }

    public static int run() {
        int number1 = 512;
        int number2 = 222;
        int number3 = 111;
        return getSmallestNumber(number1, number2, number3);
    }

}
