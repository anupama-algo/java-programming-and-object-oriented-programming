import java.util.Scanner;

class BankLoanEMIEstimator {

    static double calculateInterest(double principal, double rate, int years) {
        return (principal * rate * years) / 100;
    }

    static double calculateTotalPayable(double principal, double interest) {
        return principal + interest;
    }

    static double calculateMonthlyInstallment(double totalPayable, int months) {
        return totalPayable / months;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double principal;
        double rate;
        int years;
        int months;

        System.out.print("Principal amount: ");
        principal = sc.nextDouble();

        System.out.print("Annual interest rate: ");
        rate = sc.nextDouble();

        System.out.print("Loan period in years: ");
        years = sc.nextInt();

        System.out.print("Number of months: ");
        months = sc.nextInt();

        if (principal > 0 && rate >= 0 && years > 0 && months > 0) {

            double interest = calculateInterest(principal, rate, years);

            double totalPayable = calculateTotalPayable(principal, interest);

            double monthlyInstallment = calculateMonthlyInstallment(totalPayable, months);

            System.out.println("LOAN ESTIMATE");
            System.out.printf("Simple Interest: Rs. %.2f\n", interest);
            System.out.printf("Total Payable: Rs. %.2f\n", totalPayable);
            System.out.printf("Monthly Instalment: Rs. %.2f\n", monthlyInstallment);

        } else {
            System.out.println("Invalid input values.");
        }

        sc.close();
    }
}