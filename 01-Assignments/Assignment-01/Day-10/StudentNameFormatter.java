import java.util.Scanner;

class StudentNameFormatter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String firstName;
        String middleName;
        String lastName;

        System.out.print("First name: ");
        firstName = sc.nextLine();

        System.out.print("Middle name: ");
        middleName = sc.nextLine();

        System.out.print("Last name: ");
        lastName = sc.nextLine();


        firstName = firstName.trim();
        middleName = middleName.trim();
        lastName = lastName.trim();


        if (firstName.length() > 0 &&
            middleName.length() > 0 &&
            lastName.length() > 0) {


            firstName = firstName.substring(0, 1).toUpperCase()
                    + firstName.substring(1).toLowerCase();

            middleName = middleName.substring(0, 1).toUpperCase()
                    + middleName.substring(1).toLowerCase();

            lastName = lastName.substring(0, 1).toUpperCase()
                    + lastName.substring(1).toLowerCase();


            String fullName = firstName + " " 
                    + middleName + " " + lastName;


            String initials = firstName.charAt(0) + ". "
                    + middleName.charAt(0) + ". "
                    + lastName;


            System.out.println("Formatted Name: " + fullName);
            System.out.println("Initial Format: " + initials);

        } else {

            System.out.println("Invalid name input.");

        }


        sc.close();
    }
}