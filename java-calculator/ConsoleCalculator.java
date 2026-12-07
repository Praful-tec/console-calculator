import java.util.Scanner;

public class ConsoleCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Console Calculator ===");

        while (running) {
            printMenu();
            System.out.print("Choose an option (1-4) or type \"exit\" to quit: ");
            String choice = scanner.nextLine().trim().toLowerCase();

            if (choice.equals("exit")) {
                running = false;
                System.out.println("Goodbye!");
                continue;
            }

            if (!choice.equals("1") && !choice.equals("2") && !choice.equals("3") && !choice.equals("4")) {
                System.out.println("Invalid choice. Please enter 1, 2, 3, 4, or \"exit\".\n");
                continue;
            }

            double num1 = readNumber(scanner, "Enter the first number: ");
            double num2 = readNumber(scanner, "Enter the second number: ");

            switch (choice) {
                case "1":
                    System.out.println("Result: " + formatNumber(num1) + " + " + formatNumber(num2) + " = " + formatNumber(add(num1, num2)));
                    break;
                case "2":
                    System.out.println("Result: " + formatNumber(num1) + " - " + formatNumber(num2) + " = " + formatNumber(subtract(num1, num2)));
                    break;
                case "3":
                    System.out.println("Result: " + formatNumber(num1) + " * " + formatNumber(num2) + " = " + formatNumber(multiply(num1, num2)));
                    break;
                case "4":
                    if (num2 == 0) {
                        System.out.println("Error: Cannot divide by zero. Please try again with a non-zero divisor.");
                    } else {
                        System.out.println("Result: " + formatNumber(num1) + " / " + formatNumber(num2) + " = " + formatNumber(divide(num1, num2)));
                    }
                    break;
            }
            System.out.println();
        }

        scanner.close();
    }

    public static void printMenu() {
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
    }

    public static double readNumber(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number (for example, 12 or 3.5).");
            }
        }
    }

    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero.");
        }
        return a / b;
    }

    private static String formatNumber(double value) {
        if (value == (long) value) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
}