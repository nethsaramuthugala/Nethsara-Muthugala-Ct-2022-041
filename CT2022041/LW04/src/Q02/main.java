// Question2.java
import java.util.Scanner;

public class Question2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit: ");
        double inputFahrenheit = scanner.nextDouble();

        // Using the No-Arg constructor and the setter method
        Temperature temp = new Temperature();
        temp.setFahrenheit(inputFahrenheit);

        System.out.println("Equivalent Celsius: " + temp.toCelsius());

        scanner.close();
    }
}