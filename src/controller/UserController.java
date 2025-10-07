package controller;

import service.UserService;
import domain.User;
import java.util.List;

public class UserController {
    private UserService userService;

    public UserController() {
        this.userService = new UserService();
    }

    public void createUser(String username, String email, String role) {
        userService.createUser(username, email, role);
    }

    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    public List<User> getReporters() {
        return userService.getUsersByRole("reporter");
    }

    public List<User> getAssignees() {
        return userService.getUsersByRole("assignee");
    }

    public User getUserById(int id) {
        return userService.getUserById(id);
    }
}