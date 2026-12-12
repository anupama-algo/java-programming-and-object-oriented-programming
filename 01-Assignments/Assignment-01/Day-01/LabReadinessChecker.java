import java.util.Scanner;

public class LabReadinessChecker {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Student Name: ");
        String studentName = scanner.nextLine();

        System.out.print("Laboratory Name: ");
        String laboratoryName = scanner.nextLine();

        System.out.println("JAVA LAB READINESS CHECK");
        System.out.println("Student Name: " + studentName);
        System.out.println("Laboratory: " + laboratoryName);
        System.out.println("Status: Java environment is ready.");
        System.out.println("Compile: javac LabReadinessChecker.java");
        System.out.println("Run: java LabReadinessChecker");

        scanner.close();
    }
}
