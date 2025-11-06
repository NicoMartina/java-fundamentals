package calculator;

import java.util.Scanner;

public class Calculator {

    public static float add(float a, float b) {
        return a + b;
    }

    public static float subtract(float a, float b) {
        return a - b;
    }

    public static float multiply(float a, float b) {
        return a * b;
    }

    public static float divide(float a, float b) {
        if (b == 0) {
            System.out.println("Error: Cannot divide by zero!");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Enter a number:");
            float num1 = Float.parseFloat(scanner.nextLine());
            System.out.println("+, -, x or /?");
            String choice = scanner.nextLine();
            System.out.println("Enter a number:");
            float num2 = Float.parseFloat(scanner.nextLine());
            if (choice.equals("+")) {
                System.out.println(add(num1, num2));
            } else if (choice.equals("-")) {
                System.out.println(subtract(num1, num2));
            } else if (choice.equals("x")) {
                System.out.println(multiply(num1, num2));
            } else if (choice.equals("/")) {
                System.out.println(divide(num1, num2));
            } else {
                System.out.println("Invalid choice!");
            }

            System.out.print("\nCalculate again? (y/n): ");
            if (!scanner.nextLine().equalsIgnoreCase("y")) {
                break;
            }
        }


    }
}
