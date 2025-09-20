import java.util.Scanner;

public class AreaCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nMenu driven program for area calculation:");
            System.out.println("1. Area of Circle");
            System.out.println("2. Area of Rectangle");
            System.out.println("3. Area of Square");
            System.out.println("4. Area of Triangle");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter radius of circle: ");
                    double radius = sc.nextDouble();
                    double circleArea = Math.PI * radius * radius;
                    System.out.println("Area of circle for given radius " + radius + " is " + circleArea);
                    break;

                case 2:
                    System.out.print("Enter the length of rectangle: ");
                    double length = sc.nextDouble();
                    System.out.print("Enter the breadth of rectangle: ");
                    double breadth = sc.nextDouble();
                    double areaRectangle = length * breadth;
                    System.out.println("Area of rectangle for length " + length + " and breadth " + breadth + " is " + areaRectangle);
                    break;

                case 3:
                    System.out.print("Enter the side of square: ");
                    double side = sc.nextDouble();
                    double areaSquare = side * side;
                    System.out.println("Area of square for side " + side + " is " + areaSquare);
                    break;

                case 4:
                    System.out.print("Enter the base of triangle: ");
                    double base = sc.nextDouble();
                    System.out.print("Enter the height of triangle: ");
                    double height = sc.nextDouble();
                    double areaTriangle = 0.5 * base * height;
                    System.out.println("Area of triangle for base " + base + " and height " + height + " is " + areaTriangle);
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice, please choose from 1 to 5.");
            }

        } while (choice != 5);

        sc.close();
    }
}
