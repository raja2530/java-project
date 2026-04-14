import java.util.*;

class Calculator {

    // Addition (Method Overloading)
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    // Subtraction
    int sub(int a, int b) {
        return a - b;
    }

    double sub(double a, double b) {
        return a - b;
    }

    // Multiplication
    int mul(int a, int b) {
        return a * b;
    }

    double mul(double a, double b) {
        return a * b;
    }

    // Division with Exception Handling
    int div(int a, int b) {
        try {
            return a / b;
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero");
            return 0;
        }
    }

    double div(double a, double b) {
        try {
            return a / b;
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero");
            return 0;
        }
    }

    // Scientific Functions
    double squareRoot(double a) {
        return Math.sqrt(a);
    }

    double power(double a, double b) {
        return Math.pow(a, b);
    }

    double sine(double a) {
        return Math.sin(a);
    }

    double cosine(double a) {
        return Math.cos(a);
    }
}

public class Main {
    public static void main(String[] args) {

        Calculator calc = new Calculator();

        // Testing methods
        System.out.println("Addition (int): " + calc.add(5, 10));
        System.out.println("Addition (double): " + calc.add(5.5, 2.3));

        System.out.println("Subtraction (int): " + calc.sub(10, 4));
        System.out.println("Multiplication (double): " + calc.mul(2.5, 4.0));

        System.out.println("Division: " + calc.div(10, 2));
        System.out.println("Division by zero test:");
        calc.div(10, 0);

        System.out.println("Square Root: " + calc.squareRoot(16));
        System.out.println("Power: " + calc.power(2, 3));

        System.out.println("Sin(0): " + calc.sine(0));
        System.out.println("Cos(0): " + calc.cosine(0));
    }
}