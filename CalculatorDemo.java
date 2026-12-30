class Calculator {
    int add(int a, int b) { return a + b; }
    int sub(int a, int b) { return a - b; }
    int mul(int a, int b) { return a * b; }
    double div(int a, int b) { return (double)a / b; }
}

public class CalculatorDemo {
    public static void main(String[] args) {
        Calculator c = new Calculator();

        System.out.println(c.add(20, 10));
        System.out.println(c.sub(20, 10));
        System.out.println(c.mul(20, 10));
        System.out.println(c.div(20, 10));
    }
}