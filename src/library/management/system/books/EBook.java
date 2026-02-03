package library.management.system.books;

public class EBook extends Book {

    @Override
    public String getBookType() {
        return "E-Book";
    }

    @Override
    public int calculateBorrowDuration() {
        return 0; // E-Books can be borrowed for 14 days
    }
}
