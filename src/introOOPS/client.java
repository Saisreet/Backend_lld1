package introOOPS;

public class client {
    public static void main(String[] args) {
        bankaccount bank = new bankaccount();
       // bankaccount.ownername = "saisree";
        //bankaccount.balance = 2015;
        bank.setOwnername("saisree");
        bank.setBalance(2015.0);
         bank.deposit(2500.0);
         bank.withdraw(100.0);
    }
}
