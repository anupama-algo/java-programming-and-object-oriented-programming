import java.util.Scanner;

class EmployeeSalarySlip {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double basicSalary;
        double hra;
        double da;
        double pf;
        double grossSalary;
        double netSalary;

        System.out.print("Enter basic salary: ");
        basicSalary = sc.nextDouble();

        if (basicSalary > 0) {

            hra = basicSalary * 20 / 100;
            da = basicSalary * 10 / 100;
            pf = basicSalary * 12 / 100;

            grossSalary = basicSalary + hra + da;
            netSalary = grossSalary - pf;

            System.out.println("SALARY SLIP");
            System.out.printf("Basic Salary: Rs. %.2f\n", basicSalary);
            System.out.printf("HRA (20%%): Rs. %.2f\n", hra);
            System.out.printf("DA (10%%): Rs. %.2f\n", da);
            System.out.printf("PF (12%%): Rs. %.2f\n", pf);
            System.out.printf("Gross Salary: Rs. %.2f\n", grossSalary);
            System.out.printf("Net Salary: Rs. %.2f\n", netSalary);

        } else {
            System.out.println("Invalid salary. Enter a value greater than 0.");
        }

        sc.close();
    }
}
