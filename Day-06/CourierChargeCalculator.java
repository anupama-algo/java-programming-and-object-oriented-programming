import java.util.Scanner;

class CourierChargeCalculator {

    static double calculateCharge(double weight) {
        return weight * 50;
    }

    static double calculateCharge(double weight, double distance) {
        return (weight * 50) + distance;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int deliveryType;
        double weight;
        double distance = 0;
        double charge;

        String delivery;

        System.out.print("Delivery type: ");
        deliveryType = sc.nextInt();

        System.out.print("Weight: ");
        weight = sc.nextDouble();

        if (deliveryType == 2) {
            System.out.print("Distance: ");
            distance = sc.nextDouble();
        }

        if (weight > 0 && (deliveryType == 1 || (deliveryType == 2 && distance > 0))) {

            if (deliveryType == 1) {

                delivery = "Local";
                charge = calculateCharge(weight);

                System.out.println("COURIER CHARGE");
                System.out.println("Delivery: " + delivery);
                System.out.println("Weight: " + weight + " kg");
                System.out.printf("Charge: Rs. %.2f\n", charge);

            } else {

                delivery = "Outstation";
                charge = calculateCharge(weight, distance);

                System.out.println("COURIER CHARGE");
                System.out.println("Delivery: " + delivery);
                System.out.println("Weight: " + weight + " kg");
                System.out.println("Distance: " + distance + " km");
                System.out.printf("Charge: Rs. %.2f\n", charge);
            }

        } else {
            System.out.println("Invalid input values.");
        }

        sc.close();
    }
}