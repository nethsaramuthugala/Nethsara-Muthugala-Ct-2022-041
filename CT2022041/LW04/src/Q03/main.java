// LabWorksheet4.java
import java.util.Scanner;

public class LabWorksheet4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Accept input for the inner radius (ri)
        System.out.print("Enter the radius of the inner circle (ri): ");
        double ri = scanner.nextDouble();

        // Accept input for the outer radius (ro)
        System.out.print("Enter the radius of the outer circle (ro): ");
        double ro = scanner.nextDouble();

        // Validate input: outer radius must be greater than inner radius
        if (ri >= ro) {
            System.out.println("Error: The outer radius (ro) must be greater than the inner radius (ri).");
        } else {
            // Create the inner and outer Circle objects
            Circle innerCircle = new Circle(ri);
            Circle outerCircle = new Circle(ro);

            // Calculate the shaded area (Area of outer - Area of inner)
            double shadedArea = outerCircle.computeArea() - innerCircle.computeArea();

            // Output the results
            System.out.printf("Area of the inner circle: %.2f\n", innerCircle.computeArea());
            System.out.printf("Area of the outer circle: %.2f\n", outerCircle.computeArea());
            System.out.printf("Area of the shaded circular region: %.2f\n", shadedArea);
        }

        scanner.close();
    }
}