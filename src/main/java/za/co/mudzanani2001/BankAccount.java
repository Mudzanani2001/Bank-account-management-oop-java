package za.co.mudzanani2001;

public class BankAccount {
    private  String owner;
    private  String account;
    private  double balance;

    public BankAccount(String owner, String account, double balance) {
        this.owner = owner;
        this.account = account;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if ( amount > 0){
            balance += amount;
            System.out.println("Deposited: " + amount);
            System.out.println("New Balance:" + balance);
        }
        else {
            System.out.println("Deposited amount must be greater than 0");
        }
    }

    public void withdraw(double amount) {
        if ( amount < 0){
            balance -= amount;
            System.out.println("withdrew: " + amount);
            System.out.println("New Balance:" + balance);
        }
        else {
            System.out.println("insufficient funds available, Deposit Money");
        }
    }

    public String getOwner() {
        return owner;
    }

    public String getAccount() {
        return account;
    }

    public double checkBalance() {
        return balance;
    }
}
