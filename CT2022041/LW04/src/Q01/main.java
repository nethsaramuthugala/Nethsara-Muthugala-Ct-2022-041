// Question1.java
import java.util.Scanner;

public class Question1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double inputCelsius = scanner.nextDouble();

        // Using the parameterized constructor
        Temperature temp = new Temperature(inputCelsius);

        System.out.println("Equivalent Fahrenheit: " + temp.toFahrenheit());

        scanner.close();
    }
}