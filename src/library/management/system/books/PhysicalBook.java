package library.management.system.books;

public class PhysicalBook extends Book {

    @Override
    public String getBookType() {
        return "";
    }

    @Override
    public int calculateBorrowDuration() {
        return 0;
    }
}
