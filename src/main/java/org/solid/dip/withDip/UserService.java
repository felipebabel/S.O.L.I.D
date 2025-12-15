package org.solid.dip.withDip;

// Depends on an abstraction(Interface), not a concrete class
// DIP: Service modules should depend on abstractions, not concrete classes.
public class UserService {

    private final EmailInterface emailSender;

    public UserService(EmailInterface emailSender) {
        this.emailSender = emailSender;
    }

    public void createUser() {
        emailSender.sendEmail();
    }
}
