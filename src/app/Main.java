package app;

import view.MainView;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        try {
            // Set look and feel to system default
            javax.swing.UIManager.setLookAndFeel(javax.swing.UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Show welcome message
        JOptionPane.showMessageDialog(null,
                "Welcome to Support Ticket System!\n\n" +
                        "Please make sure your MySQL database is running and\n" +
                        "the ticket_system database is created with the required tables.",
                "Support Ticket System",
                JOptionPane.INFORMATION_MESSAGE);

        // Start the application
        MainView mainView = new MainView();
        mainView.showMainMenu();
    }
}