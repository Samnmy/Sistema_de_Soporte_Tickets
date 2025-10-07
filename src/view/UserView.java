package view;

import controller.UserController;
import domain.User;
import javax.swing.JOptionPane;
import java.util.List;

public class UserView {
    private UserController userController;

    public UserView(UserController userController) {
        this.userController = userController;
    }

    public void showUserManagement() {
        while (true) {
            String[] options = {
                    "Create User",
                    "List All Users",
                    "List Reporters",
                    "List Assignees",
                    "Back to Main Menu"
            };

            int choice = JOptionPane.showOptionDialog(
                    null,
                    "User Management",
                    "User Management",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            switch (choice) {
                case 0:
                    showCreateUserForm();
                    break;
                case 1:
                    showAllUsers();
                    break;
                case 2:
                    showReporters();
                    break;
                case 3:
                    showAssignees();
                    break;
                case 4:
                case -1:
                    return;
                default:
                    break;
            }
        }
    }

    private void showCreateUserForm() {
        try {
            String username = JOptionPane.showInputDialog("Enter username:");
            if (username == null || username.trim().isEmpty()) return;

            String email = JOptionPane.showInputDialog("Enter email:");
            if (email == null || email.trim().isEmpty()) return;

            String[] roles = {"reporter", "assignee"};
            String role = (String) JOptionPane.showInputDialog(
                    null,
                    "Select role:",
                    "Create User",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    roles,
                    roles[0]
            );
            if (role == null) return;

            userController.createUser(username, email, role);
            JOptionPane.showMessageDialog(null, "User created successfully!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error creating user: " + e.getMessage());
        }
    }

    private void showAllUsers() {
        List<User> users = userController.getAllUsers();
        displayUsers(users, "All Users");
    }

    private void showReporters() {
        List<User> reporters = userController.getReporters();
        displayUsers(reporters, "Reporters");
    }

    private void showAssignees() {
        List<User> assignees = userController.getAssignees();
        displayUsers(assignees, "Assignees");
    }

    private void displayUsers(List<User> users, String title) {
        if (users.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No users found.");
            return;
        }

        StringBuilder result = new StringBuilder(title + ":\n\n");
        for (User user : users) {
            result.append("ID: ").append(user.getId())
                    .append(" | Username: ").append(user.getUsername())
                    .append(" | Email: ").append(user.getEmail())
                    .append(" | Role: ").append(user.getRole())
                    .append("\n");
        }

        JOptionPane.showMessageDialog(null, result.toString());
    }
}