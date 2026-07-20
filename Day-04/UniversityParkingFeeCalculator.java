import java.util.Scanner;

class UniversityParkingFeeCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int vehicleType;
        int hours;
        int fee = 0;

        String vehicleName = "";

        System.out.print("Vehicle type: ");
        vehicleType = sc.nextInt();

        System.out.print("Parking hours: ");
        hours = sc.nextInt();

        if (hours >= 1 && hours <= 12) {

            switch (vehicleType) {

                case 1:
                    vehicleName = "Two-Wheeler";

                    if (hours == 1) {
                        fee = 10;
                    } else {
                        fee = 10 + (hours - 1) * 5;
                    }
                    break;

                case 2:
                    vehicleName = "Car";

                    if (hours == 1) {
                        fee = 20;
                    } else {
                        fee = 20 + (hours - 1) * 10;
                    }
                    break;

                default:
                    System.out.println("Invalid vehicle type.");
            }

            System.out.println("PARKING FEE");
            System.out.println("Vehicle: " + vehicleName);
            System.out.println("Hours: " + hours);
            System.out.println("Fee: Rs. " + fee);

        } else {
            System.out.println("Invalid parking hours.");
        }

        sc.close();
    }
}