import java.util.Scanner;

class Enrollment {

    String enrollmentId;
    String learnerName;
    String courseName;
    double fee;
    String paymentStatus;

    Enrollment(String enrollmentId, String learnerName, String courseName, double fee, String paymentStatus) {

        this.enrollmentId = enrollmentId;
        this.learnerName = learnerName;
        this.courseName = courseName;
        this.fee = fee;
        this.paymentStatus = paymentStatus;

    }

    Enrollment(String enrollmentId, String learnerName, String courseName, double fee) {

        this(enrollmentId, learnerName, courseName, fee, "Pending");

    }

    void displayEnrollment() {

        System.out.println("ENROLLMENT RECORD");
        System.out.println("ID: " + enrollmentId);
        System.out.println("Learner: " + learnerName);
        System.out.println("Course: " + courseName);
        System.out.printf("Fee: Rs. %.2f\n", fee);
        System.out.println("Payment Status: " + paymentStatus);

    }
}

public class CourseEnrollmentRecord {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enrollment ID: ");
        String id = sc.nextLine();

        System.out.print("Learner: ");
        String learner = sc.nextLine();

        System.out.print("Course: ");
        String course = sc.nextLine();

        System.out.print("Fee: ");
        double fee = sc.nextDouble();

        while (fee <= 0) {
            System.out.print("Enter valid fee: ");
            fee = sc.nextDouble();
        }

        Enrollment enrollment = new Enrollment(id, learner, course, fee);

        enrollment.displayEnrollment();

        sc.close();

    }
}