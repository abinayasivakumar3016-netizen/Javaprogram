class Notification {
    String recipient;
    String message;

    // Constructor
    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    // Copy constructor
    Notification(Notification n) {
        this.recipient = n.recipient;
        this.message = n.message;
    }

    void send() {
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
    }
}

// Email Notification
class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean attachment) {

        super(recipient, message);

        this.subject = subject;
        this.attachment = attachment;
    }

    // Copy constructor
    EmailNotification(EmailNotification e) {
        super(e);
        this.subject = e.subject;
        this.attachment = e.attachment;
    }

    void send() {
        System.out.println("\nEMAIL NOTIFICATION");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

// SMS Notification
class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(String recipient, String message,
                    String phoneNumber, int characterLimit) {

        super(recipient, message);

        this.phoneNumber = phoneNumber;
        this.characterLimit = characterLimit;
    }

    // Copy constructor
    SMSNotification(SMSNotification s) {
        super(s);
        this.phoneNumber = s.phoneNumber;
        this.characterLimit = s.characterLimit;
    }

    void send() {
        System.out.println("\nSMS NOTIFICATION");

        String shortMessage = message;

        // Truncate message if it exceeds character limit
        if (message.length() > characterLimit) {
            shortMessage = message.substring(0, characterLimit);
        }

        System.out.println("Recipient: " + recipient);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Message: " + shortMessage);
    }
}

// Push Notification
class PushNotification extends Notification {
    String deviceID;
    String priority;

    PushNotification(String recipient, String message,
                     String deviceID, String priority) {

        super(recipient, message);

        this.deviceID = deviceID;
        this.priority = priority;
    }

    // Copy constructor
    PushNotification(PushNotification p) {
        super(p);
        this.deviceID = p.deviceID;
        this.priority = p.priority;
    }

    void send() {
        System.out.println("\nPUSH NOTIFICATION");
        super.send();
        System.out.println("Device ID: " + deviceID);
        System.out.println("Priority: " + priority);
    }
}

public class NotificationTest {
    public static void main(String[] args) {

        // Create email notification
        EmailNotification email = new EmailNotification(
            "Abinaya",
            "Your order has been successfully placed!",
            "Order Confirmation",
            true
        );

        // Create SMS notification
        SMSNotification sms = new SMSNotification(
            "Abinaya",
            "Your order has been successfully placed!",
            "9876543210",
            20
        );

        // Create push notification
        PushNotification push = new PushNotification(
            "Abinaya",
            "Your order has been successfully placed!",
            "DEVICE123",
            "High"
        );

        // Send notifications through all three channels
        email.send();
        sms.send();
        push.send();

        // Create copies of previous notifications
        System.out.println("\n--- Resending Notifications as Copies ---");

        EmailNotification emailCopy = new EmailNotification(email);
        SMSNotification smsCopy = new SMSNotification(sms);
        PushNotification pushCopy = new PushNotification(push);

        emailCopy.send();
        smsCopy.send();
        pushCopy.send();
    }
}