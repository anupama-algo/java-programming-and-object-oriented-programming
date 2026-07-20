import java.util.Scanner;

class ElectricityConsumptionEstimator {

    static double calculateBill(int units) {
        return units * 6;
    }

    static double calculateBill(int units, double equipmentCharge) {
        return (units * 6) + equipmentCharge;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String consumerType;
        int units;
        double equipmentCharge = 0;

        double energyCharge;
        double totalCost;

        System.out.print("Consumer type: ");
        consumerType = sc.nextLine();

        System.out.print("Units: ");
        units = sc.nextInt();

        if (consumerType.equals("Laboratory")) {

            System.out.print("Fixed equipment charge: ");
            equipmentCharge = sc.nextDouble();
        }

        if (units > 0 && equipmentCharge >= 0) {

            energyCharge = calculateBill(units);

            if (consumerType.equals("Laboratory")) {

                totalCost = calculateBill(units, equipmentCharge);

                System.out.println("ELECTRICITY ESTIMATE");
                System.out.println("Type: Laboratory");
                System.out.printf("Energy Charge: Rs. %.2f\n", energyCharge);
                System.out.printf("Equipment Charge: Rs. %.2f\n", equipmentCharge);
                System.out.printf("Total Cost: Rs. %.2f\n", totalCost);

            } else if (consumerType.equals("Room")) {

                totalCost = calculateBill(units);

                System.out.println("ELECTRICITY ESTIMATE");
                System.out.println("Type: Room");
                System.out.printf("Energy Charge: Rs. %.2f\n", energyCharge);
                System.out.printf("Total Cost: Rs. %.2f\n", totalCost);

            } else {
                System.out.println("Invalid consumer type.");
            }

        } else {
            System.out.println("Invalid input values.");
        }

        sc.close();
    }
}