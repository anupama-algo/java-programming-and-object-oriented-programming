import java.util.Scanner;

class TaxAdjustedArray {

    static double[] addTax(double[] prices, double taxRate) {

        double[] adjustedPrices = new double[prices.length];

        for (int i = 0; i < prices.length; i++) {

            adjustedPrices[i] = prices[i] + (prices[i] * taxRate / 100);

        }

        return adjustedPrices;
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int items;
        double taxRate;

        System.out.print("Number of items: ");
        items = sc.nextInt();

        if (items > 0) {

            double[] prices = new double[items];

            System.out.print("Prices: ");

            for (int i = 0; i < items; i++) {

                prices[i] = sc.nextDouble();

                while (prices[i] < 0) {
                    System.out.print("Enter valid price: ");
                    prices[i] = sc.nextDouble();
                }
            }


            System.out.print("GST percentage: ");
            taxRate = sc.nextDouble();

            while (taxRate < 0 || taxRate > 100) {
                System.out.print("Enter GST between 0 and 100: ");
                taxRate = sc.nextDouble();
            }


            double[] adjustedPrices = addTax(prices, taxRate);


            System.out.print("ORIGINAL PRICES: ");

            for (int i = 0; i < prices.length; i++) {
                System.out.printf("%.2f ", prices[i]);
            }


            System.out.println();


            System.out.print("GST-ADJUSTED PRICES: ");

            for (int i = 0; i < adjustedPrices.length; i++) {
                System.out.printf("%.2f ", adjustedPrices[i]);
            }

        } else {
            System.out.println("Invalid number of items.");
        }


        sc.close();
    }
}