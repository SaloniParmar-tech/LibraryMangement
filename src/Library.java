import java.util.*;

public class Library {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryOperations lib = new LibraryOperations();

           while (true) {
    System.out.println("\n===== 📚 Library Management System =====");
    System.out.println("1. Add Book");
    System.out.println("2. View Books");
    System.out.println("3. Register Student");
    System.out.println("4. View Students");
    System.out.println("5. Issue Book");
    System.out.println("6. View Issued Books");
    System.out.println("7. Return Book");
    System.out.println("8. Exit");
    System.out.print("Enter your choice: ");
    int choice = sc.nextInt();
    sc.nextLine();

    switch (choice) {
        case 1:
            System.out.print("Enter Book ID: ");
            String id = sc.nextLine();
            System.out.print("Enter Title: ");
            String title = sc.nextLine();
            System.out.print("Enter Author: ");
            String author = sc.nextLine();
            lib.addBook(new Book(id, title, author));
            break;
        case 2:
            lib.viewBooks();
            break;
        case 3:
            System.out.print("Enter Student ID: ");
            String sid = sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            lib.registerStudent(new Student(sid, name));
            break;
        case 4:
            lib.viewStudents();
            break;
        case 5:
            System.out.print("Enter Book ID to issue: ");
            String bid = sc.nextLine();
            System.out.print("Enter Student ID: ");
            String stid = sc.nextLine();
            lib.issueBook(bid, stid);
            break;
        case 6:
            lib.viewIssuedBooks();
            break;
        case 7:
            System.out.print("Enter Book ID to return: ");
            String rbId = sc.nextLine();
            System.out.print("Enter Student ID: ");
            String rsId = sc.nextLine();
            lib.returnBook(rbId, rsId);
            break;
        case 8:
            System.out.println("👋 Exiting the system...");
            return;
        default:
            System.out.println("❌ Invalid choice! Try again.");
    }
}

    }
}
