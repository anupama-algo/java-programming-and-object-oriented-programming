import java.util.Scanner;

class CollegeEmailValidator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String email;
        String domain;

        boolean valid = true;

        System.out.print("Email: ");
        email = sc.nextLine();

        email = email.trim();

        System.out.print("Required domain: ");
        domain = sc.nextLine();

        int atPosition = email.indexOf('@');

        if (atPosition <= 0) {
            valid = false;
        }

        if (email.indexOf('@') != email.lastIndexOf('@')) {
            valid = false;
        }

        if (!email.endsWith(domain)) {
            valid = false;
        }


        System.out.println("EMAIL VALIDATION");
        System.out.println("Email: " + email);

        if (valid) {
            System.out.println("Status: Valid college email");
        } else {
            System.out.println("Status: Invalid college email");
        }


        sc.close();
    }
}