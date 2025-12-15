package org.solid.dip.withoutDip;

import org.solid.srp.withSrp.EmailService;

// It directly instantiates dependencies using `new`, which increases coupling
// This class depends on concrete implementations instead of abstractions.
public class UserService {

    private final EmailService emailService = new EmailService();

    public void createUser() {
        //create user
        emailService.sendEmail();
    }
}
