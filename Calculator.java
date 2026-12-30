import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("First number: ");
        double a = input.nextDouble();

        System.out.print("Operator (+ - * / %): ");
        char op = input.next().charAt(0);

        System.out.print("Second number: ");
        double b = input.nextDouble();

        if (op == '+') {
            System.out.println(a + b);
        } else if (op == '-') {
            System.out.println(a - b);
        } else if (op == '*') {
            System.out.println(a * b);
        } else if ((op == '/' || op == '%') && b == 0) {
            System.out.println("Cannot divide by zero");
        } else if (op == '/') {
            System.out.println(a / b);
        } else if (op == '%') {
            System.out.println(a % b);
        } else {
            System.out.println("Unknown operator");
        }
    }
}