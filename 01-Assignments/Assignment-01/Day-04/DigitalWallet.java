import java.util.Scanner;

class DigitalWallet {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance;
        double amount;
        int choice;

        System.out.print("Initial balance: ");
        balance = sc.nextDouble();

        do {

            System.out.println("1. Add Money");
            System.out.println("2. Make Payment");
            System.out.println("3. View Balance");
            System.out.println("4. Exit");

            System.out.print("Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Amount: ");
                    amount = sc.nextDouble();

                    if (amount > 0) {
                        balance = balance + amount;
                        System.out.println("Money added successfully.");
                    } else {
                        System.out.println("Invalid amount.");
                    }
                    break;

                case 2:
                    System.out.print("Amount: ");
                    amount = sc.nextDouble();

                    if (amount > 0 && amount <= balance) {
                        balance = balance - amount;
                        System.out.println("Payment completed.");
                    } else {
                        System.out.println("Invalid payment amount.");
                    }
                    break;

                case 3:
                    System.out.printf("Current Balance: Rs. %.2f\n", balance);
                    break;

                case 4:
                    System.out.println("Thank you.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        sc.close();
    }
}