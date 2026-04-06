class ArithmeticOperators {
    void calculate(int a, int b) {
        System.out.println("Arithmetic Operations:");
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));
    }
}
public class op {
    public static void main(String[] args) {
        int a = 20;
        int b = 4;

        ArithmeticOperators obj = new ArithmeticOperators();
        obj.calculate(a, b);
    }
}