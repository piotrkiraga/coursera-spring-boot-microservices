package pl.kiraga.example.coursera.module2.designpatterns.strategy;

public class PaymentContext {

    PaymentStrategy paymentStrategy;

    public void setStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void executePayment() {
        paymentStrategy.pay();
    }

}
