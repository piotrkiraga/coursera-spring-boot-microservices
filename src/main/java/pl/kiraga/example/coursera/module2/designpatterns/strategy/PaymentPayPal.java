package pl.kiraga.example.coursera.module2.designpatterns.strategy;

public class PaymentPayPal implements PaymentStrategy {

    @Override
    public void pay() {
        System.out.println("Payment with PayPal");
    }

}
