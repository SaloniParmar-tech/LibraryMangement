import java.io.*;
import java.util.*;

public class LibraryOperations {
    private static final String BOOK_FILE = "books.txt";
    private static final String STUDENT_FILE = "students.txt";

    // Add a new book
    public void addBook(Book book) {
        try (FileWriter fw = new FileWriter(BOOK_FILE, true)) {
            fw.write(book.toString() + "\n");
            System.out.println("✅ Book added successfully!");
        } catch (IOException e) {
            System.out.println("❌ Error while adding book: " + e.getMessage());
        }
    }

    // View all books
    public void viewBooks() {
        try (BufferedReader br = new BufferedReader(new FileReader(BOOK_FILE))) {
            String line;
            System.out.println("\n📚 List of Books:");
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println("ID: " + data[0] + " | Title: " + data[1] +
                        " | Author: " + data[2] + " | Issued: " + data[3]);
            }
        } catch (IOException e) {
            System.out.println("⚠️ No books found yet!");
        }
    }

    // Register a new student
    public void registerStudent(Student student) {
        try (FileWriter fw = new FileWriter(STUDENT_FILE, true)) {
            fw.write(student.toString() + "\n");
            System.out.println("✅ Student registered successfully!");
        } catch (IOException e) {
            System.out.println("❌ Error while registering student: " + e.getMessage());
        }
    }

    // View all students
    public void viewStudents() {
        try (BufferedReader br = new BufferedReader(new FileReader(STUDENT_FILE))) {
            String line;
            System.out.println("\n👩‍🎓 List of Students:");
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println("ID: " + data[0] + " | Name: " + data[1]);
            }
        } catch (IOException e) {
            System.out.println("⚠️ No students registered yet!");
        }
    }
        // Issue a book to a student
    public void issueBook(String bookId, String studentId) {
        try (FileWriter fw = new FileWriter("issuedBooks.txt", true)) {
            fw.write(bookId + "," + studentId + "\n");
            System.out.println("✅ Book issued successfully!");
        } catch (IOException e) {
            System.out.println("❌ Error while issuing book: " + e.getMessage());
        }
    }

    // View all issued books
    public void viewIssuedBooks() {
        try (BufferedReader br = new BufferedReader(new FileReader("issuedBooks.txt"))) {
            String line;
            System.out.println("\n📘 Issued Books:");
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println("Book ID: " + data[0] + " | Student ID: " + data[1]);
            }
        } catch (IOException e) {
            System.out.println("⚠️ No books have been issued yet!");
        }
    }

    // Return a book
    public void returnBook(String bookId, String studentId) {
        File inputFile = new File("issuedBooks.txt");
        File tempFile = new File("temp.txt");

        boolean found = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                // If record matches, skip writing it → means book returned
                if (data[0].equals(bookId) && data[1].equals(studentId)) {
                    found = true;
                    continue;
                }
                writer.write(line + System.lineSeparator());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Replace old file with updated one
        if (found) {
            inputFile.delete();
            tempFile.renameTo(inputFile);
            System.out.println("✅ Book returned successfully!");
        } else {
            tempFile.delete();
            System.out.println("⚠️ No matching issued record found!");
        }
    }

}
