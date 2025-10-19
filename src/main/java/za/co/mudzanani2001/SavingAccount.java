package za.co.mudzanani2001;

public class SavingAccount extends BankAccount{
    private  double interestRate;

    public SavingAccount(String owner, String account, double initialBalance, double interestRate) {
        super(owner, account, initialBalance);
        this.interestRate = interestRate;
    }

    public void applyInterest() {
        double interest = checkBalance() * interestRate /100;
        deposit(interest);
        System.out.println("Interest earned is " + interest);
        System.out.println( " New Balance: " + checkBalance());
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        if ( interestRate > 0){
            this.interestRate = interestRate;
        }
        else {
            System.out.println("interest rate must be greater ha 0");
        }
    }
}
