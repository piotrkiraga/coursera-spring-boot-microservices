package pl.kiraga.example.coursera.module2.designpatterns.factory;

public class SmsNotification implements Notification {

    @Override
    public void send() {
        System.out.println("SMS notification sent");
    }

}
