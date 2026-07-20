import java.util.Scanner;

class Room {

    int roomNumber;
    String roomType;
    double dailyRate;
    boolean available;


    Room(int roomNumber, String roomType, double dailyRate) {

        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.dailyRate = dailyRate;
        this.available = true;

    }


    void bookRoom(int days) {

        if (available == true && days > 0) {

            double amount = dailyRate * days;

            available = false;


            System.out.println("BOOKING DETAILS");
            System.out.println("Room: " + roomNumber 
                    + " - " + roomType);

            System.out.println("Days: " + days);

            System.out.printf("Total Amount: Rs. %.2f\n",
                    amount);

            System.out.println("Status: Booked");


        } else {

            System.out.println("Room is not available.");

        }

    }

}


class HotelRoomBooking {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        int roomNumber;
        String roomType;
        double dailyRate;
        int stayDays;


        System.out.print("Room number: ");
        roomNumber = sc.nextInt();


        sc.nextLine();


        System.out.print("Room type: ");
        roomType = sc.nextLine();


        System.out.print("Daily rate: ");
        dailyRate = sc.nextDouble();


        while (dailyRate <= 0) {

            System.out.print("Enter valid daily rate: ");
            dailyRate = sc.nextDouble();

        }


        System.out.print("Stay days: ");
        stayDays = sc.nextInt();


        while (stayDays <= 0) {

            System.out.print("Enter valid stay days: ");
            stayDays = sc.nextInt();

        }


        Room room1 = new Room(
                roomNumber, roomType, dailyRate);


        Room room2 = new Room(
                306, "Standard", 1500);


        room1.bookRoom(stayDays);


        room2.bookRoom(2);


        sc.close();

    }

}