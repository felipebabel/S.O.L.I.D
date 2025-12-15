package org.solid.isp.withIsp;

// High cohesion: only user-related methods used
// ISP Rule: Clients should not be forced to depend on methods they do not use.
public class UserService implements UserInterface {

    @Override
    public void createUser() {

    }

    @Override
    public void deleteUser() {

    }
}
