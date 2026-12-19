package algorithms.recursion;

public class RecursionCallDemo {
    public static int callsitself(int n) {
        System.out.println(n);
        if (n == 0) {
            return 0;
        } else {
        callsitself(n - 1);
            System.out.println(n);
            return callsitself(n-1);
        }
    }

    public static void main(String[] args) {
        RecursionCallDemo sc = new RecursionCallDemo();
        sc.callsitself(6);
    }
}
