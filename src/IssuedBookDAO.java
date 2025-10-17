import java.sql.*;
import java.time.LocalDate;

public class IssuedBookDAO {
    private BookDAO bookDAO = new BookDAO();

    public void issueBook(int bookId, int studentId) {
        if (!bookDAO.reduceQuantity(bookId)) {
            System.out.println("❌ Book not available!");
            return;
        }

        String query = "INSERT INTO issued_books (book_id, student_id, issue_date) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setInt(1, bookId);
            pst.setInt(2, studentId);
            pst.setDate(3, Date.valueOf(LocalDate.now()));
            pst.executeUpdate();
            System.out.println("✅ Book issued successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewIssuedBooks() {
        String query = """
            SELECT ib.id, b.title, s.name, ib.issue_date, ib.return_date
            FROM issued_books ib
            JOIN books b ON ib.book_id = b.id
            JOIN students s ON ib.student_id = s.id
        """;
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("\n📘 Issued Books:");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + ". " + rs.getString("title") + " → " +
                        rs.getString("name") + " | Issued: " + rs.getDate("issue_date") +
                        " | Returned: " + rs.getDate("return_date"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // New method: Return book by bookId and studentId
    public void returnBook(int bookId, int studentId) {
        String getIssueQuery = "SELECT id FROM issued_books WHERE book_id = ? AND student_id = ? AND return_date IS NULL";
        String updateReturn = "UPDATE issued_books SET return_date = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst1 = conn.prepareStatement(getIssueQuery);
             PreparedStatement pst2 = conn.prepareStatement(updateReturn)) {

            pst1.setInt(1, bookId);
            pst1.setInt(2, studentId);
            ResultSet rs = pst1.executeQuery();
            if (rs.next()) {
                int issueId = rs.getInt("id");
                pst2.setDate(1, Date.valueOf(LocalDate.now()));
                pst2.setInt(2, issueId);
                pst2.executeUpdate();
                bookDAO.increaseQuantity(bookId);
                System.out.println("✅ Book returned successfully!");
            } else {
                System.out.println("❌ No matching issued book found for this Book ID and Student ID!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Existing method: Return book by issueId (optional, keep if used elsewhere)
    public void returnBookByIssueId(int issueId) {
        String getBookQuery = "SELECT book_id FROM issued_books WHERE id = ?";
        String updateReturn = "UPDATE issued_books SET return_date = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst1 = conn.prepareStatement(getBookQuery);
             PreparedStatement pst2 = conn.prepareStatement(updateReturn)) {

            pst1.setInt(1, issueId);
            ResultSet rs = pst1.executeQuery();
            if (rs.next()) {
                int bookId = rs.getInt("book_id");
                pst2.setDate(1, Date.valueOf(LocalDate.now()));
                pst2.setInt(2, issueId);
                pst2.executeUpdate();
                bookDAO.increaseQuantity(bookId);
                System.out.println("✅ Book returned successfully!");
            } else {
                System.out.println("❌ Invalid Issue ID!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}