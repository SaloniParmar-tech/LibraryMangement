import java.util.*;

public class Library {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Books books = new Books();
        Students students = new Students();
        IssuedBook issued = new IssuedBook();

        while (true) {
            System.out.println("\n===== 📖 Library Management System =====");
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
                case 1 -> {
                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();
                    books.addBook(new Book(title, author, qty));
                }
                case 2 -> books.viewBooks();
                case 3 -> {
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    students.registerStudent(new Student(name));
                }
                case 4 -> students.viewStudents();
                case 5 -> {
                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();
                    System.out.print("Enter Student ID: ");
                    int studentId = sc.nextInt();
                    issued.issueBook(bookId, studentId);
                }
                case 6 -> issued.viewIssuedBooks();
                case 7 -> {
                    System.out.print("Enter Issue ID: ");
                    int issueId = sc.nextInt();
                    issued.returnBook(issueId);
                }
                case 8 -> {
                    System.out.println("👋 Exiting... Goodbye!");
                    System.exit(0);
                }
                default -> System.out.println("❌ Invalid choice!");
            }
        }
    }
}
