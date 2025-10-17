import java.sql.*;

public class BookDAO {

    public void addBook(Book book) {
        String query = "INSERT INTO books (title, author, quantity) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setString(1, book.getTitle());
            pst.setString(2, book.getAuthor());
            pst.setInt(3, book.getQuantity());
            pst.executeUpdate();
            System.out.println("✅ Book added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewBooks() {
        String query = "SELECT * FROM books";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("\n📚 List of Books:");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + ". " + rs.getString("title") +
                        " by " + rs.getString("author") + " (Qty: " + rs.getInt("quantity") + ")");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean reduceQuantity(int bookId) {
        String query = "UPDATE books SET quantity = quantity - 1 WHERE id = ? AND quantity > 0";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setInt(1, bookId);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void increaseQuantity(int bookId) {
        String query = "UPDATE books SET quantity = quantity + 1 WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setInt(1, bookId);
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
