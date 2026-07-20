import java.util.Scanner;

class CafeteriaReceiptGenerator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String itemName;
        double unitPrice;
        int quantity;
        double gstRate;

        double subtotal;
        double gstAmount;
        double grandTotal;

        System.out.print("Item name: ");
        itemName = sc.nextLine();

        System.out.print("Unit price: ");
        unitPrice = sc.nextDouble();

        System.out.print("Quantity: ");
        quantity = sc.nextInt();

        System.out.print("GST rate: ");
        gstRate = sc.nextDouble();

        if (unitPrice > 0 && quantity > 0 && gstRate >= 0 && gstRate <= 100) {

            subtotal = unitPrice * quantity;
            gstAmount = subtotal * gstRate / 100;
            grandTotal = subtotal + gstAmount;

            System.out.println("CAFETERIA RECEIPT");
            System.out.println("Item: " + itemName);
            System.out.printf("Subtotal: Rs. %.2f\n", subtotal);
            System.out.printf("GST: Rs. %.2f\n", gstAmount);
            System.out.printf("Grand Total: Rs. %.2f\n", grandTotal);

        } else {
            System.out.println("Invalid input values.");
        }

        sc.close();
    }
}
