package temperatureconverter;


import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Would you like the temperature in Celsius or Fahrenheit?");

            String choice = scanner.nextLine().toLowerCase();
            if (choice.equals("exit")) {
                System.out.println("Goodbye!");
                break;
            }

            System.out.println("Enter the current temperature:");
            float temperature = Float.parseFloat(scanner.nextLine());


            if (choice.equals("celsius")) {
                float celsius = (temperature - 32) * 5 / 9;
                System.out.printf("Your temperature is Celsius: %.2f°C%n", celsius);
            } else if (choice.equals("fahrenheit")) {
                float fahren = (temperature * 9 / 5) + 32;
                System.out.printf("Your temperature is Fahrenheit: %.2f°F%n", fahren);
            }
        }

        scanner.close();
    }
}
