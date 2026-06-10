package strategy.Payment;

public class OnlinePayment implements PaymentStrategy {
    @Override
    public void processPayment(double amount) {
        System.out.println("Online Psyment Received..");
    }
}
