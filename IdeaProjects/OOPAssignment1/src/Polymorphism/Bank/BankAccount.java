package Polymorphism.Bank;

public class BankAccount {
    private String bankAcc;
    private double totBalance;

    public BankAccount(String bankAcc, double totBalance) {
        this.bankAcc = bankAcc;
        this.totBalance = totBalance;
    }

    public void deposit(double amt)
    {
        this.totBalance += amt;
    }

    public void withdraw(double amt)
    {
        if(this.totBalance >= amt)
            this.totBalance -= amt;
    }
}
