import java.util.Scanner;

class Learner {

    String learnerId;
    String name;
    double courseFee;
    double amountPaid;
    int[] attendance;

    Learner(String learnerId, String name, double courseFee,
            double amountPaid, int[] attendance) {

        this.learnerId = learnerId;
        this.name = name;
        this.courseFee = courseFee;
        this.amountPaid = amountPaid;
        this.attendance = attendance;

    }

    double calculatePendingFee() {

        return courseFee - amountPaid;

    }

    double calculateAttendancePercentage() {

        int present = 0;

        for (int i = 0; i < attendance.length; i++) {

            if (attendance[i] == 1) {

                present++;

            }

        }

        return (double) present * 100 / attendance.length;

    }

    String isCertificateEligible() {

        if (calculatePendingFee() > 0) {

            return "Not Eligible (fee pending)";

        }

        if (calculateAttendancePercentage() < 75) {

            return "Not Eligible (attendance shortage)";

        }

        return "Eligible";

    }

    void displayReport() {

        System.out.println("ID: " + learnerId);
        System.out.println("Name: " + name);
        System.out.printf("Pending Fee: Rs. %.2f%n",
                calculatePendingFee());
        System.out.printf("Attendance: %.2f%%%n",
                calculateAttendancePercentage());
        System.out.println("Certificate Eligibility: "
                + isCertificateEligible());

    }

}

public class TrainingCentreFeeAndAttendanceSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numberOfLearners;

        System.out.print("Number of learners: ");
        numberOfLearners = sc.nextInt();

        while (numberOfLearners <= 0) {

            System.out.print("Enter valid number of learners: ");
            numberOfLearners = sc.nextInt();

        }

        Learner[] learners = new Learner[numberOfLearners];

        sc.nextLine();

        for (int i = 0; i < numberOfLearners; i++) {

            System.out.println("\nLearner " + (i + 1));

            System.out.print("Learner ID: ");
            String id = sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Course Fee: ");
            double fee = sc.nextDouble();

            while (fee <= 0) {

                System.out.print("Enter valid course fee: ");
                fee = sc.nextDouble();

            }

            System.out.print("Amount Paid: ");
            double paid = sc.nextDouble();

            while (paid < 0 || paid > fee) {

                System.out.print("Enter valid amount paid: ");
                paid = sc.nextDouble();

            }

            int[] attendance = new int[7];

            System.out.println("Attendance for 7 sessions (1-Present, 0-Absent):");

            for (int j = 0; j < 7; j++) {

                attendance[j] = sc.nextInt();

                while (attendance[j] != 0 && attendance[j] != 1) {

                    System.out.print("Enter 0 or 1: ");
                    attendance[j] = sc.nextInt();

                }

            }

            sc.nextLine();

            learners[i] = new Learner(id, name, fee, paid, attendance);

        }

        System.out.println("\nLEARNER REPORT\n");

        for (int i = 0; i < numberOfLearners; i++) {

            learners[i].displayReport();

            System.out.println();

        }

        sc.close();

    }

}