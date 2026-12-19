package examples.overloading;

public class Calculator {
    // 1. Two integers
    int add(int a, int b) {
        return a + b;
    }

    // 2. Three integers (different number of parameters)
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // 3. Two doubles (different data type)
    double add(double a, double b) {
        return a + b;
    }
}

class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println(calc.add(5, 10));
        System.out.println(calc.add(5, 10, 15));
        System.out.println(calc.add(2.5, 3.5));
    }
}
