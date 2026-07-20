import java.util.Scanner;

class MonthlySalesPerformance {

    static void readSales(double[] sales, Scanner sc) {

        for (int i = 0; i < sales.length; i++) {

            sales[i] = sc.nextDouble();

            while (sales[i] < 0) {
                System.out.print("Enter valid sales amount: ");
                sales[i] = sc.nextDouble();
            }
        }
    }


    static double calculateTotal(double[] sales) {

        double total = 0;

        for (int i = 0; i < sales.length; i++) {
            total = total + sales[i];
        }

        return total;
    }


    static double calculateAverage(double[] sales) {

        double total = calculateTotal(sales);

        return total / sales.length;
    }


    static int countTargetMonths(double[] sales, double target) {

        int count = 0;

        for (int i = 0; i < sales.length; i++) {

            if (sales[i] >= target) {
                count++;
            }
        }

        return count;
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] sales = new double[12];

        double target;
        double annualSales;
        double averageSales;
        int targetMonths;

        System.out.print("Monthly sales: ");
        readSales(sales, sc);

        System.out.print("Target: ");
        target = sc.nextDouble();

        while (target < 0) {
            System.out.print("Enter valid target: ");
            target = sc.nextDouble();
        }

        annualSales = calculateTotal(sales);

        averageSales = calculateAverage(sales);

        targetMonths = countTargetMonths(sales, target);


        System.out.println("SALES PERFORMANCE");
        System.out.printf("Annual Sales: Rs. %.2f\n", annualSales);
        System.out.printf("Average Monthly Sales: Rs. %.2f\n", averageSales);
        System.out.println("Months Achieving Target: " + targetMonths);


        sc.close();
    }
}