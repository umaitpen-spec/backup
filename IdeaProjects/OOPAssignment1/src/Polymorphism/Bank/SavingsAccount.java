package Polymorphism.Bank;

public class SavingsAccount extends BankAccount{
    private double totBalance;

    public SavingsAccount(String bankAcc, double totBalance) {
        super(bankAcc, totBalance);
    }

    @Override
    public void withdraw(double amt)
    {
        if(this.totBalance >= amt && this.totBalance >= 100 )
            this.totBalance -= amt;
    }
}
