package library;

import java.awt.print.Book;

public class librarian extends user {
    private String employeeNumber;


    librarian(String name,  String contactInfo,String employeeNumber) {
        super(name, contactInfo);
        this.employeeNumber = employeeNumber;
    }
    public  void dispalyDashboard() {
        System.out.println("Librarian Dashboard");
        System.out.println("Employee Number: " + employeeNumber);
    }

    public  boolean canBorrowBooks() {
        return true;
    }

    public void addNewBooks(Book book) {
        System.out.println("Adding new book");
    };

    public void removeBook(Book book) {
        System.out.println("Removing book");
    };
}