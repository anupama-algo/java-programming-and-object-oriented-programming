import java.util.Scanner;

class SemesterResultCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int mark1, mark2, mark3, mark4, mark5;
        int total;
        double percentage;
        boolean result;

        System.out.print("Enter marks of five subjects: ");

        mark1 = sc.nextInt();
        mark2 = sc.nextInt();
        mark3 = sc.nextInt();
        mark4 = sc.nextInt();
        mark5 = sc.nextInt();

        if (mark1 >= 0 && mark1 <= 100 &&
            mark2 >= 0 && mark2 <= 100 &&
            mark3 >= 0 && mark3 <= 100 &&
            mark4 >= 0 && mark4 <= 100 &&
            mark5 >= 0 && mark5 <= 100) {

            total = mark1 + mark2 + mark3 + mark4 + mark5;

            percentage = (total / 500.0) * 100;

            result = percentage >= 40;

            System.out.println("SEMESTER RESULT");
            System.out.println("Total Marks: " + total + " / 500");
            System.out.printf("Percentage: %.2f%%\n", percentage);

            if (result) {
                System.out.println("Result: PASS");
            } else {
                System.out.println("Result: FAIL");
            }

        } else {
            System.out.println("Invalid marks. Enter marks between 0 and 100.");
        }

        sc.close();
    }
}
