// Simple Calculator - Second Assessment
public class Calci {
    public int add(int a, int b) {
        return a + b;
    }
    public int subtract(int a, int b) {
        return a - b;
    }
    public int multiply(int a, int b) {
        return a * b;
    }
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }
    public static void main(String[] args) {
        Calci calci = new Calci();
        System.out.println("Add: " + calci.add(10, 5));
        System.out.println("Subtract: " + calci.subtract(10, 5));
        System.out.println("Multiply: " + calci.multiply(10, 5));
        System.out.println("Divide: " + calci.divide(10, 5));
    }
}
