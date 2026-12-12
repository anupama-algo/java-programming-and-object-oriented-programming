import java.util.Scanner;

class Employee {

    int id;
    String name;
    String department;
    double salary;


    Employee() {

        id = 0;
        name = "Unknown";
        department = "Not Assigned";
        salary = 0.0;

    }


    Employee(String name, double salary) {

        this.name = name;
        this.salary = salary;
        id = 0;
        department = "Not Assigned";

    }


    Employee(int id, String name, String department, double salary) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;

    }


    void displayEmployee1() {

        System.out.println("Employee 1: Default record created");

    }


    void displayEmployee2() {

        System.out.printf("Employee 2: %s, Rs. %.2f\n",
                name, salary);

    }


    void displayEmployee3() {

        System.out.printf("Employee 3: %d, %s, %s, Rs. %.2f\n",
                id, name, department, salary);

    }

}


class EmployeeRecordConstructor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        Employee employee1 = new Employee();


        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Salary: ");
        double salary = sc.nextDouble();


        while (salary < 0) {

            System.out.print("Enter valid salary: ");
            salary = sc.nextDouble();

        }


        Employee employee2 = new Employee(name, salary);


        sc.nextLine();


        // Input for third object
        System.out.print("ID: ");
        int id = sc.nextInt();

        sc.nextLine();


        System.out.print("Name: ");
        String name2 = sc.nextLine();


        System.out.print("Department: ");
        String department = sc.nextLine();


        System.out.print("Salary: ");
        double salary2 = sc.nextDouble();


        while (salary2 < 0) {

            System.out.print("Enter valid salary: ");
            salary2 = sc.nextDouble();

        }


        Employee employee3 =
                new Employee(id, name2, department, salary2);


        System.out.println();


        employee1.displayEmployee1();

        employee2.displayEmployee2();

        employee3.displayEmployee3();


        sc.close();

    }
}