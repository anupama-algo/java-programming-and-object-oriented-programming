import java.util.Scanner;

class Book {

    String bookId;
    String title;
    String author;
    boolean issueStatus;


    void assignData(String bookId, String title, String author) {

        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.issueStatus = false;

    }


    void issueBook() {

        if (issueStatus == false) {

            issueStatus = true;
            System.out.println("Book issued successfully.");

        } else {

            System.out.println("Book is already issued.");

        }

    }


    void returnBook() {

        if (issueStatus == true) {

            issueStatus = false;
            System.out.println("Book returned successfully.");

        } else {

            System.out.println("Book is already available.");

        }

    }


    void displayBook() {

        System.out.println("BOOK DETAILS");
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);


        if (issueStatus == true) {

            System.out.println("Book Status: Issued");

        } else {

            System.out.println("Book Status: Available");

        }

    }

}


class LibraryBookStatus {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        Book book1 = new Book();
        Book book2 = new Book();


        String id;
        String title;
        String author;


        System.out.print("Book ID: ");
        id = sc.nextLine();


        System.out.print("Title: ");
        title = sc.nextLine();


        System.out.print("Author: ");
        author = sc.nextLine();


        book1.assignData(id, title, author);


        book2.assignData("B102", "Java Basics", "James Gosling");


        book1.issueBook();


        book1.displayBook();


        book1.returnBook();


        book1.displayBook();


        sc.close();

    }
}