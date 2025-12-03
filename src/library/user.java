package library;

import java.util.Scanner;

public  abstract class user {
    private String userId;
    private String name;
    private String contactInfo;
    public static int totaluser=0;


    user(){
      userId = generateUniqueId()
    }
    user(String name, String contactInfo){
        this.userId = generateUniqueId();
        this.name = name;
        this.contactInfo = contactInfo;
    }
    user(user other){
        this.name = other.name;
        this.contactInfo = other.contactInfo;
        this.userId = generateUniqueId();

    }
    private String generateUniqueId(){
        totaluser++;
        return "user"+totaluser;
    }
    public abstract void displayDashboard();
    public abstract  boolean canBorrowBooks();




    public String getUserId() {
        return userId;
    }
    public String getname(){
        return name;
    }
    public String getcontactInfo(){
        return contactInfo;
    }
    public void setname(String name){
        this.name = name;
    }
     public void  setcontactInfo(String contactInfo){
        this.contactInfo = contactInfo;
    }
}
