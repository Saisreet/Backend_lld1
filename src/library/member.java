package library;

public class member extends user{
    private int borrowBooksCount;
    private final static int MAX_BORROW_LIMIT=5;


    Member(){
        super();
        borrowBooksCount=0;

    }
    Member(String name,String contactInfo){
        super(name,contactInfo);
        borrowBooksCount=0;

    }
     public  void displayDashboard(){
        System.out.println("MEMBER DASHBOARD");
        System.out.println("Name: "+ name);
        System.out.println("Contact: "+contactInfo);
        System.out.println("borrowBooksCount: "+borrowBooksCount);

     }
     public boolean canBorrowBooks(){
     return borrowBooksCount<MAX_BORROW_LIMIT ;
      }
 }