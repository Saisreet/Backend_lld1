package library;

public abstract class Book implements lendable{
    private String isbn;
    private String title;
    private String author;
    private boolean isAvailable;

    Book(String isbn,String title,String author,boolean isAvailable) {

        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.isAvailable = isAvailable;
    }
    public boolean lend(user user) {
        if(isAvailable && user.canBorrowBooks()) {
            isAvailable = false;
            return true;
        }
        return false;
    }
    public void returnBook() {
        isAvailable = true;
        
    }
}
