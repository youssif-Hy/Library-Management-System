package library.management.system.books;

public abstract class Book {
    private String bookID;
    private String title;
    private String author;
    private String category;
    private boolean isAvailable;

    public abstract String getBookType();
    public abstract int calculateBorrowDuration();
}
