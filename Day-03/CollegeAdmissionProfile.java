import java.util.Scanner;

class CollegeAdmissionProfile {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);

        String name;
        int rollNumber;
        String programme;
        int semester;
        String email;
        String city;

        System.out.print("Enter name: ");
        name = sc.nextLine();

        System.out.print("Enter roll number: ");
        rollNumber = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter programme: ");
        programme = sc.nextLine();

        System.out.print("Enter semester: ");
        semester = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter email: ");
        email = sc.nextLine();

        System.out.print("Enter city: ");
        city = sc.nextLine();

        if (rollNumber > 0 && semester > 0) {

            System.out.println("ADMISSION PROFILE");
            System.out.println("Name: " + name);
            System.out.println("Roll Number: " + rollNumber);
            System.out.println("Programme: " + programme);
            System.out.println("Semester: " + semester);
            System.out.println("Email: " + email);
            System.out.println("City: " + city);

        } else {
            System.out.println("Invalid roll number or semester.");
        }

        sc.close();
    }
}
