import java.util.Scanner;

class Student {

    int rollNumber;
    String name;
    int marks;
    int attendance;


    void assignData(int rollNumber, String name, int marks, int attendance) {

        this.rollNumber = rollNumber;
        this.name = name;
        this.marks = marks;
        this.attendance = attendance;

    }


    String calculateResult() {

        if (marks >= 40) {
            return "PASS";
        } else {
            return "FAIL";
        }

    }


    void displayProfile() {

        System.out.println(rollNumber + " - " + name 
                + " - Marks: " + marks
                + " - Attendance: " + attendance 
                + "% - " + calculateResult());

    }
}


class StudentAcademicProfile {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        int numberOfStudents;


        System.out.print("Number of students: ");
        numberOfStudents = sc.nextInt();


        if (numberOfStudents > 0) {

            Student[] students = new Student[numberOfStudents];


            for (int i = 0; i < numberOfStudents; i++) {

                students[i] = new Student();


                int rollNumber;
                String name;
                int marks;
                int attendance;


                System.out.print("Student " + (i + 1) + ": ");

                rollNumber = sc.nextInt();
                name = sc.next();
                marks = sc.nextInt();
                attendance = sc.nextInt();


                while (marks < 0 || marks > 100) {

                    System.out.print("Enter marks between 0 and 100: ");
                    marks = sc.nextInt();

                }


                while (attendance < 0 || attendance > 100) {

                    System.out.print("Enter attendance between 0 and 100: ");
                    attendance = sc.nextInt();

                }


                students[i].assignData(
                        rollNumber, name, marks, attendance);

            }


            System.out.println("STUDENT PROFILES");


            for (int i = 0; i < numberOfStudents; i++) {

                students[i].displayProfile();

            }


        } else {

            System.out.println("Invalid number of students.");

        }


        sc.close();

    }
}