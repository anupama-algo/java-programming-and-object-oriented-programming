import java.util.Scanner;

class FiveSubjectMarksDashboard {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] marks = new int[5];

        int total = 0;
        int passedSubjects = 0;
        int failedSubjects = 0;

        double average;

        System.out.print("Marks: ");

        for (int i = 0; i < 5; i++) {

            marks[i] = sc.nextInt();

            while (marks[i] < 0 || marks[i] > 100) {
                System.out.print("Enter marks between 0 and 100: ");
                marks[i] = sc.nextInt();
            }
        }

        for (int i = 0; i < 5; i++) {

            total = total + marks[i];

            if (marks[i] >= 40) {
                passedSubjects++;
            } else {
                failedSubjects++;
            }
        }

        average = total / 5.0;

        System.out.println("MARKS DASHBOARD");
        System.out.println("Total: " + total);
        System.out.printf("Average: %.2f\n", average);
        System.out.println("Passed Subjects: " + passedSubjects);
        System.out.println("Failed Subjects: " + failedSubjects);

        sc.close();
    }
}