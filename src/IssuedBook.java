import java.sql.Date;

public class IssuedBook {
    private int id;
    private int bookId;
    private int studentId;
    private Date issueDate;
    private Date returnDate;

    public IssuedBook(int bookId, int studentId, Date issueDate) {
        this.bookId = bookId;
        this.studentId = studentId;
        this.issueDate = issueDate;
    }

    public int getId() { return id; }
    public int getBookId() { return bookId; }
    public int getStudentId() { return studentId; }
    public Date getIssueDate() { return issueDate; }
    public Date getReturnDate() { return returnDate; }
}
