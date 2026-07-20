import java.util.Scanner;

class DailyExpenseTracker {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] expenses = new double[7];

        double totalSpending = 0;
        double averageSpending;
        double budgetLimit;

        int daysAboveBudget = 0;

        System.out.print("Expenses: ");

        for (int i = 0; i < 7; i++) {

            expenses[i] = sc.nextDouble();

            while (expenses[i] < 0) {
                System.out.print("Enter a valid expense: ");
                expenses[i] = sc.nextDouble();
            }
        }

        System.out.print("Daily budget limit: ");
        budgetLimit = sc.nextDouble();

        while (budgetLimit < 0) {
            System.out.print("Enter a valid budget limit: ");
            budgetLimit = sc.nextDouble();
        }

        for (int i = 0; i < 7; i++) {

            totalSpending = totalSpending + expenses[i];

            if (expenses[i] > budgetLimit) {
                daysAboveBudget++;
            }
        }

        averageSpending = totalSpending / 7;

        System.out.println("EXPENSE REPORT");
        System.out.printf("Total Spending: Rs. %.2f\n", totalSpending);
        System.out.printf("Average Daily Spending: Rs. %.2f\n", averageSpending);
        System.out.println("Days Above Budget: " + daysAboveBudget);

        sc.close();
    }
}