import java.util.Scanner;

class Vehicle {

    String vehicleNumber;
    int vehicleType;
    int hours;

    Vehicle(String vehicleNumber, int vehicleType, int hours) {

        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.hours = hours;

    }

}

class ParkingTicket {

    Vehicle vehicle;
    int fee;

    ParkingTicket(Vehicle vehicle) {

        this.vehicle = vehicle;
        fee = calculateFee();

    }

    int calculateFee() {

        if (vehicle.vehicleType == 1) {

            if (vehicle.hours == 1) {

                return 10;

            }

            return 10 + (vehicle.hours - 1) * 5;

        }

        if (vehicle.hours == 1) {

            return 20;

        }

        return 20 + (vehicle.hours - 1) * 10;

    }

    void displayTicket(int number) {

        String type;

        if (vehicle.vehicleType == 1) {

            type = "Two-wheeler";

        } else {

            type = "Car";

        }

        System.out.println(
                "TICKET " + number + ": "
                        + vehicle.vehicleNumber + ", "
                        + type + ", "
                        + vehicle.hours + " hours, Fee Rs. "
                        + fee);

    }

}

public class UniversityParkingTicketSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numberOfVehicles;
        int totalRevenue = 0;

        System.out.print("Number of vehicles: ");
        numberOfVehicles = sc.nextInt();

        while (numberOfVehicles <= 0) {

            System.out.print("Enter valid number of vehicles: ");
            numberOfVehicles = sc.nextInt();

        }

        ParkingTicket[] tickets = new ParkingTicket[numberOfVehicles];

        sc.nextLine();

        for (int i = 0; i < numberOfVehicles; i++) {

            System.out.println("\nVehicle " + (i + 1));

            System.out.print("Vehicle Number: ");
            String number = sc.nextLine();

            System.out.print("Vehicle Type (1-Two Wheeler, 2-Car): ");
            int type = sc.nextInt();

            while (type != 1 && type != 2) {

                System.out.print("Enter 1 or 2: ");
                type = sc.nextInt();

            }

            System.out.print("Parking Hours: ");
            int hours = sc.nextInt();

            while (hours < 1 || hours > 12) {

                System.out.print("Enter hours between 1 and 12: ");
                hours = sc.nextInt();

            }

            Vehicle vehicle = new Vehicle(number, type, hours);

            tickets[i] = new ParkingTicket(vehicle);

            totalRevenue = totalRevenue + tickets[i].fee;

            sc.nextLine();

        }

        System.out.println();

        for (int i = 0; i < numberOfVehicles; i++) {

            tickets[i].displayTicket(i + 1);

        }

        System.out.println();
        System.out.println("Total Revenue: Rs. " + totalRevenue);

        sc.close();

    }

}