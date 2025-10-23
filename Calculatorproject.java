import java.util.Scanner;

public class Calculatorproject {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a, b;
        char op;
        double result = 0;
        boolean valid = true;

        System.out.println("=== Simple Calculator ===");
        System.out.print("Enter first number: ");
        a = sc.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        op = sc.next().charAt(0);

        System.out.print("Enter second number: ");
        b = sc.nextDouble();

        switch (op) {
            case '+':
                result = a + b;
                break;
            case '-':
                result = a - b;
                break;
            case '*':
                result = a * b;
                break;
            case '/':
                if (b != 0)
                    result = a / b;
                else {
                    System.out.println("Error: Division by zero!");
                    valid = false;
                }
                break;
            default:
                System.out.println("Invalid operator!");
                valid = false;
        }

        if (valid)
            System.out.println("Result: " + result);

        sc.close();
    }
}
