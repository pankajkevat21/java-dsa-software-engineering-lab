package algorithms.arrays;

public class XorSwapValues {
    public static void main(String[] args) {

        int a = 10;
        int b = 20;

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        /*  using multiple and division method
        a = a * b;
        b = a / b;
        a = a / b;

// using + & - method
        a = a + b;
        b = a - b;
        a = a - b;
         */
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}
