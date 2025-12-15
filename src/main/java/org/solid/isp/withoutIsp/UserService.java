package org.solid.isp.withoutIsp;

// This class only needs user operations, but it is forced to implement unrelated
// methods like sendEmail and generateReport
public class UserService implements UserInterface{
    @Override
    public void createUser() {

    }

    @Override
    public void deleteUser() {

    }

    @Override
    public void sendEmail() {

    }

    @Override
    public void generateReport() {

    }
}
