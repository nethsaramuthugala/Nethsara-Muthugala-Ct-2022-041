// Circle.java
public class Circle {
    private double radius;

    // No-Arg Constructor
    public Circle() {
        this.radius = 0.0;
    }

    // Parameterized Constructor
    public Circle(double radius) {
        this.radius = radius;
    }

    // Method to set the radius
    public void setRadius(double radius) {
        this.radius = radius;
    }

    // Method to compute the area
    public double computeArea() {
        return Math.PI * radius * radius;
    }

    // Method to compute the circumference
    public double computeCircumference() {
        return 2 * Math.PI * radius;
    }
}