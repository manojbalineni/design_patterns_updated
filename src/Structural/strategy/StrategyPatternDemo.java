package Structural.strategy;

// 4. Client Code
public class StrategyPatternDemo {
    public static void main(String[] args) {
        PaymentContext context = new PaymentContext();

        // Pay using Credit Card
        context.setPaymentStrategy(new CreditCardPayment("1234-5678-9876"));
        context.checkout(500);

        // Pay using PayPal
        context.setPaymentStrategy(new PayPalPayment("user@example.com"));
        context.checkout(1000);

        // Pay using UPI
        context.setPaymentStrategy(new UpiPayment("user@upi"));
        context.checkout(200);
    }
}
