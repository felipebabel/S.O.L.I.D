package org.solid.srp.withSrp;

//UserService does not know how to validate or how to send emails — it only knows when to do it.
//High Cohesion
public class UserService {

    private final EmailService emailService;

    private final ValidateUserData validateUserData;

    public UserService(EmailService emailService, ValidateUserData validateUserData) {
        this.emailService = emailService;
        this.validateUserData = validateUserData;
    }

    public void createUser() {
        // validateUserData.validate(...)
        // save user
        // emailService.send(...)
    }

    public void deleteUser() {
        // delete user
    }

}
