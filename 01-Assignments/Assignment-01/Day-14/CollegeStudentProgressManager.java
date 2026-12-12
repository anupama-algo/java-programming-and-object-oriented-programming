import java.util.Scanner;

class Student {

    int rollNumber;
    String name;
    int[] marks;
    double attendance;

    Student(int rollNumber, String name, int[] marks, double attendance) {

        this.rollNumber = rollNumber;
        this.name = name;
        this.marks = marks;
        this.attendance = attendance;

    }

    int calculateTotal() {

        int total = 0;

        for (int i = 0; i < marks.length; i++) {

            total = total + marks[i];

        }

        return total;

    }

    double calculateAverage() {

        return (double) calculateTotal() / marks.length;

    }

    String getResult() {

        if (calculateAverage() >= 40) {

            return "PASS";

        }

        return "FAIL";

    }

    String getAttendanceStatus() {

        if (attendance >= 75) {

            return "Satisfactory";

        }

        return "Shortage";

    }

}

public class CollegeStudentProgressManager {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numberOfStudents;

        System.out.print("Number of students: ");
        numberOfStudents = sc.nextInt();

        while (numberOfStudents <= 0) {

            System.out.print("Enter valid number of students: ");
            numberOfStudents = sc.nextInt();

        }

        Student[] students = new Student[numberOfStudents];

        for (int i = 0; i < numberOfStudents; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Roll Number: ");
            int rollNumber = sc.nextInt();

            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            int[] marks = new int[5];

            System.out.println("Enter marks of 5 subjects:");

            for (int j = 0; j < 5; j++) {

                marks[j] = sc.nextInt();

                while (marks[j] < 0 || marks[j] > 100) {

                    System.out.print("Enter marks between 0 and 100: ");
                    marks[j] = sc.nextInt();

                }

            }

            System.out.print("Attendance: ");
            double attendance = sc.nextDouble();

            while (attendance < 0 || attendance > 100) {

                System.out.print("Enter attendance between 0 and 100: ");
                attendance = sc.nextDouble();

            }

            students[i] = new Student(rollNumber, name, marks, attendance);

        }

        System.out.println("\nCLASS REPORT");

        for (int i = 0; i < numberOfStudents; i++) {

            System.out.printf("%d %s - Total: %d, Average: %.2f, Result: %s, Attendance: %s%n",
                    students[i].rollNumber,
                    students[i].name,
                    students[i].calculateTotal(),
                    students[i].calculateAverage(),
                    students[i].getResult(),
                    students[i].getAttendanceStatus());

        }

        sc.close();

    }

}