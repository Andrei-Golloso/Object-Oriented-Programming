package Object_Oriented_Programming.Object_and_classes;

import java.util.Scanner;

class Circle {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }
}

class Triangle {
    private double base;
    private double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    public double getArea() {
        return 0.5 * base * height;
    }
}

class Temperature {
    private double temperature;

    public Temperature(double temperature) {
        this.temperature = temperature;
    }

    public double toFahrenheit() {
        return (temperature * 9 / 5) + 32;
    }

    public double toCelsius() {
        return (temperature - 32) * 5 / 9;
    }
}

public class Object_and_Classes {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Area of Circle");
            System.out.println("2. Area of Triangle");
            System.out.println("3. Fahrenheit to Celsius");
            System.out.println("4. Celsius to Fahrenheit");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter radius of the circle: ");
                    double radius = scanner.nextDouble();

                    Circle circle = new Circle(radius);

                    System.out.println("Area of Circle: " + circle.getArea());
                    break;

                case 2:
                    System.out.print("Enter base of the triangle: ");
                    double base = scanner.nextDouble();

                    System.out.print("Enter height of the triangle: ");
                    double height = scanner.nextDouble();

                    Triangle triangle = new Triangle(base, height);

                    System.out.println("Area of Triangle: " + triangle.getArea());
                    break;

                case 3:
                    System.out.print("Enter temperature in Fahrenheit: ");
                    double fahrenheit = scanner.nextDouble();

                    Temperature tempF = new Temperature(fahrenheit);

                    System.out.println("Temperature in Celsius: "
                            + tempF.toCelsius());
                    break;

                case 4:
                    System.out.print("Enter temperature in Celsius: ");
                    double celsius = scanner.nextDouble();

                    Temperature tempC = new Temperature(celsius);

                    System.out.println("Temperature in Fahrenheit: "
                            + tempC.toFahrenheit());
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 5);

        scanner.close();
    }
}