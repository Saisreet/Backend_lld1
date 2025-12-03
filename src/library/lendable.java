package library;

public interface lendable {
    boolean lend(user user);
    void returnBook(user user);
    boolean isAvailable();
}

