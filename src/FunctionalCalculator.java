import java.util.function.BiFunction;

public class FunctionalCalculator {


    public static Integer calculate(int num1, int num2, BiFunction<Integer, Integer, Integer> operation) {

        return operation.apply(num1, num2);
    }

    public static void main(String[] args) {

        // Define operations using lambda expressions

        BiFunction<Integer, Integer, Integer> addition =
                (a, b) -> a + b;

        BiFunction<Integer, Integer, Integer> subtraction =
                (a, b) -> a - b;

        BiFunction<Integer, Integer, Integer> multiplication =
                (a, b) -> a * b;

        BiFunction<Integer, Integer, Integer> division =
                (a, b) -> {
                    if (b == 0) {
                        throw new ArithmeticException("Cannot divide by zero.");
                    }
                    return a / b;
                };

        int num1 = 10;
        int num2 = 5;

        // Test operations

        System.out.println("Addition: " + num1 + " + " + num2 + " = "
                + calculate(num1, num2, addition));

        System.out.println("Subtraction: " + num1 + " - " + num2 + " = "
                + calculate(num1, num2, subtraction));

        System.out.println("Multiplication: " + num1 + " * " + num2 + " = "
                + calculate(num1, num2, multiplication));

        System.out.println("Division: " + num1 + " / " + num2 + " = "
                + calculate(num1, num2, division));
    }
}

// MAY BE MAIN METHOD SHOULD BE IN THIS CLASS.