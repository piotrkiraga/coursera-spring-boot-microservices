package pl.kiraga.example.coursera.module2.designpatterns.strategy;

public class PaymentCard implements PaymentStrategy {

    @Override
    public void pay() {
        System.out.println("Payment with CARD");
    }

}
