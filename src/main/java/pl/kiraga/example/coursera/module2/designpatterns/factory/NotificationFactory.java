package pl.kiraga.example.coursera.module2.designpatterns.factory;

public class NotificationFactory {

    public static final String EMAIL = "email";
    public static final String SMS = "sms";

    public static Notification createNotification(String type) {
        if (EMAIL.equalsIgnoreCase(type)) {
            return new EmailNotification();
        } else if (SMS.equalsIgnoreCase(type)) {
            return new SmsNotification();
        } else {
            throw new IllegalArgumentException("Invalid notification type: " + type);
        }
    }

}
