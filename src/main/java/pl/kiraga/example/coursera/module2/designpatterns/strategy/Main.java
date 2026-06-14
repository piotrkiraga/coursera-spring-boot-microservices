package pl.kiraga.example.coursera.module2.designpatterns.strategy;

public class Main {

    public static void main(String[] args) {

        PaymentContext context = new PaymentContext();

        context.setStrategy(new PaymentCard());
        context.executePayment();

        context.setStrategy(new PaymentPayPal());
        context.executePayment();

    }

}
