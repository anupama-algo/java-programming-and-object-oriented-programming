import java.util.Scanner;

class ClassAttendanceAnalysis {

    static void readAttendance(double[] values, Scanner sc) {

        for (int i = 0; i < values.length; i++) {

            values[i] = sc.nextDouble();

            while (values[i] < 0 || values[i] > 100) {
                System.out.print("Enter attendance between 0 and 100: ");
                values[i] = sc.nextDouble();
            }
        }
    }

    static double calculateAverage(double[] values) {

        double total = 0;

        for (int i = 0; i < values.length; i++) {
            total = total + values[i];
        }

        return total / values.length;
    }

    static int countShortage(double[] values, double limit) {

        int count = 0;

        for (int i = 0; i < values.length; i++) {

            if (values[i] < limit) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int students;
        double average;
        int shortage;

        System.out.print("Number of students: ");
        students = sc.nextInt();

        if (students > 0) {

            double[] attendance = new double[students];

            System.out.print("Attendance: ");
            readAttendance(attendance, sc);

            average = calculateAverage(attendance);

            shortage = countShortage(attendance, 75);

            System.out.println("CLASS ATTENDANCE");
            System.out.printf("Class Average: %.2f%%\n", average);
            System.out.println("Students Below 75%: " + shortage);

        } else {
            System.out.println("Invalid number of students.");
        }

        sc.close();
    }
}