// Topic - 10 : Method Overriding

/*
 * METHOD OVERRIDING
 *
 * A subclass overrides an inherited instance method by providing
 * its own implementation with a compatible signature.
 */

class Notification {
    void send() {
        System.out.println("Sending a general notification");
    }
}

class EmailNotification extends Notification {
    @Override
    void send() {
        System.out.println("Sending an email notification");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        // Calling the Overridden Method
        EmailNotification notification = new EmailNotification();
        notification.send();
    }
}
