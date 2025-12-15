package org.solid.ocp.withoutOcp;

// UserService must be modified every time a new notification type is added
// Violates the Open/Closed Principle (OCP)
public class UserService {

    public void createUser(String value, String notificationType) {

        if (notificationType.equals("EMAIL")) {
            sendEmail(value);
        } else if (notificationType.equals("SMS")) {
            sendSms(value);
        } else if (notificationType.equals("WHATSAPP")) {
            sendWhatsApp(value);
        }
    }

    private void sendEmail(String value) {
    }

    private void sendSms(String value) {
    }

    private void sendWhatsApp(String value) {
    }
}
