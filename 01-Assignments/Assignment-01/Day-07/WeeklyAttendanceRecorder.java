import java.util.Scanner;

class WeeklyAttendanceRecorder {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] attendance = new int[7];

        int presentDays = 0;
        int absentDays;
        double percentage;

        System.out.print("Attendance for 7 days: ");

        for (int i = 0; i < 7; i++) {

            attendance[i] = sc.nextInt();

            while (attendance[i] != 0 && attendance[i] != 1) {
                System.out.print("Enter only 0 or 1: ");
                attendance[i] = sc.nextInt();
            }
        }

        for (int i = 0; i < 7; i++) {

            if (attendance[i] == 1) {
                presentDays++;
            }
        }

        absentDays = 7 - presentDays;

        percentage = (presentDays / 7.0) * 100;

        System.out.println("WEEKLY ATTENDANCE");
        System.out.println("Present Days: " + presentDays);
        System.out.println("Absent Days: " + absentDays);
        System.out.printf("Attendance: %.2f%%\n", percentage);

        sc.close();
    }
}