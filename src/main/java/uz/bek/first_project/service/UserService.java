package uz.bek.first_project.service;

import uz.bek.first_project.model.entity.User;

public interface UserService {

    /**
     * Gets user by username from db.
     *
     * @param username - unique user name
     * @return {@link User} entity.
     */
    User getUserByUsername(String username);

    /**
     *
     * @param user
     * @return
     */
    User createUser(User user);

    boolean login(String username, String password);
}
