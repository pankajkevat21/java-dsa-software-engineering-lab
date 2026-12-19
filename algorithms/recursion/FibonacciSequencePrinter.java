package algorithms.recursion;

public class FibonacciSequencePrinter {
    static void fabo(int a, int b, int target) {
        if (target <= 0) {
            return;
        }

        System.out.println(a);

        fabo(b, a + b, target - 1);
    }
    public static void main(String[] args) {
        fabo(0, 1, 10);
    }

}
