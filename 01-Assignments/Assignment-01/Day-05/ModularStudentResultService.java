import java.util.Scanner;

class ModularStudentResultService {

    static int calculateTotal(int mark1, int mark2, int mark3, int mark4, int mark5) {
        return mark1 + mark2 + mark3 + mark4 + mark5;
    }

    static double calculatePercentage(int total, int maximumMarks) {
        return (total / (double) maximumMarks) * 100;
    }

    static boolean isPassed(double percentage) {
        return percentage >= 40;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int mark1;
        int mark2;
        int mark3;
        int mark4;
        int mark5;

        System.out.print("Marks: ");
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

            int total = calculateTotal(mark1, mark2, mark3, mark4, mark5);

            double percentage = calculatePercentage(total, 500);

            boolean status = isPassed(percentage);

            System.out.println("STUDENT RESULT");
            System.out.println("Total: " + total);
            System.out.printf("Percentage: %.2f%%\n", percentage);

            if (status) {
                System.out.println("Status: PASS");
            } else {
                System.out.println("Status: FAIL");
            }

        } else {
            System.out.println("Invalid marks.");
        }

        sc.close();
    }
}