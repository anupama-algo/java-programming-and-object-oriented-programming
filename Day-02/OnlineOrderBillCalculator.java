import java.util.Scanner;

class OnlineOrderBillCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double price;
        int quantity;
        double deliveryCharge;
        double discountPercentage;

        double subtotal;
        double discountAmount;
        double finalAmount;

        System.out.print("Enter item price: ");
        price = sc.nextDouble();

        System.out.print("Enter quantity: ");
        quantity = sc.nextInt();

        System.out.print("Enter delivery charge: ");
        deliveryCharge = sc.nextDouble();

        System.out.print("Enter discount percentage: ");
        discountPercentage = sc.nextDouble();

        if (price > 0 && quantity > 0 && deliveryCharge >= 0 && discountPercentage >= 0 && discountPercentage <= 100) {

            subtotal = price * quantity;

            discountAmount = subtotal * discountPercentage / 100;

            finalAmount = subtotal - discountAmount + deliveryCharge;

            System.out.println("ORDER BILL");
            System.out.printf("Subtotal: Rs. %.2f\n", subtotal);
            System.out.printf("Discount: Rs. %.2f\n", discountAmount);
            System.out.printf("Delivery Charge: Rs. %.2f\n", deliveryCharge);
            System.out.printf("Final Payable Amount: Rs. %.2f\n", finalAmount);

        } else {
            System.out.println("Invalid input values.");
        }

        sc.close();
    }
}

