public class Book {
    private String id;
    private String title;
    private String author;
    private boolean isIssued;

    // Constructor
    public Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false; // when added, not issued
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return isIssued; }
    public void setIssued(boolean issued) { isIssued = issued; }

    // To save easily in file
    @Override
    public String toString() {
        return id + "," + title + "," + author + "," + isIssued;
    }
}
