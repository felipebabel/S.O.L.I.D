package org.solid.ocp.withOcp;

// Add new behavior by extension, not by modifying existing code (OCP)
// Closed for modification, open for extension
// Example: Adding WhatsApp will create a new class and UserService stays untouched
// Behavior extended via polymorphism
public class UserService {

    private final NotificationSender notificationSender;

    public UserService(NotificationSender notificationSender) {
        this.notificationSender = notificationSender;
    }

    public void createUser(String value) {
        // user creation logic
        notificationSender.send(value);
    }

}
