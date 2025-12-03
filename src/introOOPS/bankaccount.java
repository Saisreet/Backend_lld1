package introOOPS;

import java.util.ArrayList;

public class bankaccount {
    private double  balance;
    private String ownername;
    private ArrayList<String> transactionHistory = new ArrayList<String>();

    public bankaccount() {
        balance = 0;
        ownername = "";
    }
     public bankaccount( double balance, String ownername ) {
         this.balance = balance;
         this.ownername = ownername;
     }

    public void deposit(double amount) {
        if (amount >0) {
            balance = balance + amount;
            transactionHistory.add("deposit $" + amount );
        }
    }
    public void withdraw(double amount) {
        if (amount >0 && balance >= amount) {
            balance = balance - amount;
            transactionHistory.add("withdraw $" + amount );
        }
    }
    public void transactionHistory(){
        System.out.println(transactionHistory);
    }


    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }
    public String getOwnername() {
        return ownername;
    }
    public void setOwnername(String ownername) {
        this.ownername = ownername;
    }
}
