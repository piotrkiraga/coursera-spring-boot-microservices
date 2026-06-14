package pl.kiraga.example.coursera.module2.designpatterns.factory;

public class Main {

    public static void main(String[] args) {

        Notification notificationSms = NotificationFactory.createNotification(NotificationFactory.SMS);
        notificationSms.send();

        Notification notificationEmail = NotificationFactory.createNotification(NotificationFactory.EMAIL);
        notificationEmail.send();

    }

}
