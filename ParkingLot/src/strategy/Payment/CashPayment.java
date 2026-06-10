package strategy.Payment;

public class CashPayment implements PaymentStrategy {
    @Override
    public void processPayment(double amount) {
        System.out.println("Cash Psyment Received..");
    }
}
