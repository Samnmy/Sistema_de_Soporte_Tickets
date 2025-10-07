package view;

import controller.TicketController;
import controller.UserController;
import domain.Ticket;
import domain.User;
import domain.Category;
import domain.Status;
import javax.swing.JOptionPane;
import java.util.List;
import java.util.Map;

public class MainView {
    private TicketController ticketController;
    private UserController userController;
    private TicketView ticketView;
    private UserView userView;

    public MainView() {
        this.ticketController = new TicketController();
        this.userController = new UserController();
        this.ticketView = new TicketView(ticketController, userController);
        this.userView = new UserView(userController);
    }

    public void showMainMenu() {
        while (true) {
            String[] options = {
                    "Create Ticket",
                    "Assign Ticket",
                    "Change Ticket Status",
                    "Search by Status and Category",
                    "List by Assignee",
                    "Top 3 Categories",
                    "Manage Users",
                    "Exit"
            };

            int choice = JOptionPane.showOptionDialog(
                    null,
                    "Support Ticket System - Main Menu",
                    "Ticket System",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            switch (choice) {
                case 0:
                    ticketView.showCreateTicketForm();
                    break;
                case 1:
                    ticketView.showAssignTicketForm();
                    break;
                case 2:
                    ticketView.showChangeStatusForm();
                    break;
                case 3:
                    ticketView.showSearchByStatusAndCategory();
                    break;
                case 4:
                    ticketView.showTicketsByAssignee();
                    break;
                case 5:
                    ticketView.showTopCategories();
                    break;
                case 6:
                    userView.showUserManagement();
                    break;
                case 7:
                case -1: // Close button
                    JOptionPane.showMessageDialog(null, "Goodbye!");
                    return;
                default:
                    break;
            }
        }
    }
}