// Q12: Notification System

// Abstract class
abstract class Notification {
    private String recipient;  // encapsulated field

    public Notification(String recipient) {
        if (recipient == null || recipient.isEmpty()) {
            throw new IllegalArgumentException("Recipient cannot be empty!");
        }
        this.recipient = recipient;
    }

    public String getRecipient() {
        return recipient;
    }

    // abstract method to be overridden
    public abstract void send();
}

// Subclass for Email
class EmailNotification extends Notification {
    private String emailMessage;

    public EmailNotification(String recipient, String emailMessage) {
        super(recipient);
        if (emailMessage == null || emailMessage.isEmpty()) {
            throw new IllegalArgumentException("Email message cannot be empty!");
        }
        this.emailMessage = emailMessage;
    }

    @Override
    public void send() {
        System.out.println("Sending Email to " + getRecipient() + ": " + emailMessage);
    }
}

// Subclass for SMS
class SMSNotification extends Notification {
    private String smsMessage;

    public SMSNotification(String recipient, String smsMessage) {
        super(recipient);
        if (smsMessage == null || smsMessage.isEmpty()) {
            throw new IllegalArgumentException("SMS message cannot be empty!");
        }
        this.smsMessage = smsMessage;
    }

    @Override
    public void send() {
        System.out.println("Sending SMS to " + getRecipient() + ": " + smsMessage);
    }
}

// Subclass for Push Notification
class PushNotification extends Notification {
    private String pushMessage;

    public PushNotification(String recipient, String pushMessage) {
        super(recipient);
        if (pushMessage == null || pushMessage.isEmpty()) {
            throw new IllegalArgumentException("Push message cannot be empty!");
        }
        this.pushMessage = pushMessage;
    }

    @Override
    public void send() {
        System.out.println("Sending Push Notification to " + getRecipient() + ": " + pushMessage);
    }
}

// Main class to test
public class NotificationSystem{
    public static void main(String[] args) {
        try {
            Notification email = new EmailNotification("khadka@gmail.com", "Hello khadka!");
            Notification sms = new SMSNotification("9876543210", "Your OTP is 1234");
            Notification push = new PushNotification("sandesh", "You have a new alert");

            // Polymorphism in action
            email.send();
            sms.send();
            push.send();

            // Example with error
            Notification bad = new EmailNotification("", "This will fail");
            bad.send();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
