package METODER;

public class MetodExempel1 {
    public static void main(String[] args) {

        System.out.println(minFunction(50, 100));
    }

    // modifier returnType namnOFMethod(Parameter List) {
        //method body
    //}
    public static int minFunction(int n1, int n2) {
        int min;

        if (n1 > n2)
            min = n2;
        
        else    
            min = n1;
        
        return min;
    }
}
