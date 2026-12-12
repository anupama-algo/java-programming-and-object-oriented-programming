import java.util.Scanner;

class CampusAreaUtility {

    static double area(double side) {
        return side * side;
    }

    static double area(double length, double width) {
        return length * width;
    }

    static double area(int radius) {
        return 3.14 * radius * radius;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String choice;
        double result = 0;

        System.out.print("Choice: ");
        choice = sc.nextLine();

        if (choice.equals("Square")) {

            double side;

            System.out.print("Side: ");
            side = sc.nextDouble();

            if (side > 0) {
                result = area(side);

                System.out.println("AREA RESULT");
                System.out.println("Shape: Square");
                System.out.printf("Area: %.2f square units\n", result);
            } else {
                System.out.println("Invalid value.");
            }

        } else if (choice.equals("Rectangle")) {

            double length;
            double width;

            System.out.print("Length: ");
            length = sc.nextDouble();

            System.out.print("Width: ");
            width = sc.nextDouble();

            if (length > 0 && width > 0) {

                result = area(length, width);

                System.out.println("AREA RESULT");
                System.out.println("Shape: Rectangle");
                System.out.printf("Area: %.2f square units\n", result);

            } else {
                System.out.println("Invalid value.");
            }

        } else if (choice.equals("Circle")) {

            int radius;

            System.out.print("Radius: ");
            radius = sc.nextInt();

            if (radius > 0) {

                result = area(radius);

                System.out.println("AREA RESULT");
                System.out.println("Shape: Circle");
                System.out.printf("Area: %.2f square units\n", result);

            } else {
                System.out.println("Invalid value.");
            }

        } else {
            System.out.println("Invalid shape choice.");
        }

        sc.close();
    }
}