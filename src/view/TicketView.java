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

public class TicketView {
    private TicketController ticketController;
    private UserController userController;

    public TicketView(TicketController ticketController, UserController userController) {
        this.ticketController = ticketController;
        this.userController = userController;
    }

    public void showCreateTicketForm() {
        try {
            // Get reporters
            List<User> reporters = userController.getReporters();
            if (reporters.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No reporters available. Please create a reporter user first.");
                return;
            }

            // Get categories
            List<Category> categories = ticketController.getAllCategories();
            if (categories.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No categories available.");
                return;
            }

            // Input fields
            String title = JOptionPane.showInputDialog("Enter ticket title:");
            if (title == null || title.trim().isEmpty()) return;

            String description = JOptionPane.showInputDialog("Enter ticket description:");
            if (description == null || description.trim().isEmpty()) return;

            // Select reporter
            User[] reporterArray = reporters.toArray(new User[0]);
            User selectedReporter = (User) JOptionPane.showInputDialog(
                    null,
                    "Select reporter:",
                    "Create Ticket",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    reporterArray,
                    reporterArray[0]
            );
            if (selectedReporter == null) return;

            // Select category
            Category[] categoryArray = categories.toArray(new Category[0]);
            Category selectedCategory = (Category) JOptionPane.showInputDialog(
                    null,
                    "Select category:",
                    "Create Ticket",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    categoryArray,
                    categoryArray[0]
            );
            if (selectedCategory == null) return;

            // Create ticket
            ticketController.createTicket(title, description, selectedReporter.getId(), selectedCategory.getId());
            JOptionPane.showMessageDialog(null, "Ticket created successfully!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error creating ticket: " + e.getMessage());
        }
    }

    public void showAssignTicketForm() {
        try {
            List<Ticket> tickets = ticketController.getAllTickets();
            if (tickets.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No tickets available.");
                return;
            }

            List<User> assignees = userController.getAssignees();
            if (assignees.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No assignees available. Please create an assignee user first.");
                return;
            }

            // Select ticket
            Ticket[] ticketArray = tickets.toArray(new Ticket[0]);
            Ticket selectedTicket = (Ticket) JOptionPane.showInputDialog(
                    null,
                    "Select ticket to assign:",
                    "Assign Ticket",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    ticketArray,
                    ticketArray[0]
            );
            if (selectedTicket == null) return;

            // Select assignee
            User[] assigneeArray = assignees.toArray(new User[0]);
            User selectedAssignee = (User) JOptionPane.showInputDialog(
                    null,
                    "Select assignee:",
                    "Assign Ticket",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    assigneeArray,
                    assigneeArray[0]
            );
            if (selectedAssignee == null) return;

            // Assign ticket
            ticketController.assignTicket(selectedTicket.getId(), selectedAssignee.getId());
            JOptionPane.showMessageDialog(null, "Ticket assigned successfully!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error assigning ticket: " + e.getMessage());
        }
    }

    public void showChangeStatusForm() {
        try {
            List<Ticket> tickets = ticketController.getAllTickets();
            if (tickets.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No tickets available.");
                return;
            }

            List<Status> statuses = ticketController.getAllStatuses();
            if (statuses.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No statuses available.");
                return;
            }

            // Select ticket
            Ticket[] ticketArray = tickets.toArray(new Ticket[0]);
            Ticket selectedTicket = (Ticket) JOptionPane.showInputDialog(
                    null,
                    "Select ticket:",
                    "Change Status",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    ticketArray,
                    ticketArray[0]
            );
            if (selectedTicket == null) return;

            // Select status
            Status[] statusArray = statuses.toArray(new Status[0]);
            Status selectedStatus = (Status) JOptionPane.showInputDialog(
                    null,
                    "Select new status:",
                    "Change Status",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    statusArray,
                    statusArray[0]
            );
            if (selectedStatus == null) return;

            // Change status
            ticketController.changeTicketStatus(selectedTicket.getId(), selectedStatus.getName());
            JOptionPane.showMessageDialog(null, "Ticket status updated successfully!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error changing ticket status: " + e.getMessage());
        }
    }

    public void showSearchByStatusAndCategory() {
        try {
            List<Status> statuses = ticketController.getAllStatuses();
            List<Category> categories = ticketController.getAllCategories();

            if (statuses.isEmpty() || categories.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No statuses or categories available.");
                return;
            }

            // Select status
            Status[] statusArray = statuses.toArray(new Status[0]);
            Status selectedStatus = (Status) JOptionPane.showInputDialog(
                    null,
                    "Select status:",
                    "Search Tickets",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    statusArray,
                    statusArray[0]
            );
            if (selectedStatus == null) return;

            // Select category
            Category[] categoryArray = categories.toArray(new Category[0]);
            Category selectedCategory = (Category) JOptionPane.showInputDialog(
                    null,
                    "Select category:",
                    "Search Tickets",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    categoryArray,
                    categoryArray[0]
            );
            if (selectedCategory == null) return;

            // Search tickets
            List<Ticket> tickets = ticketController.getTicketsByStatusAndCategory(
                    selectedStatus.getName(), selectedCategory.getName());

            if (tickets.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No tickets found with the selected criteria.");
                return;
            }

            // Display results
            StringBuilder result = new StringBuilder("Tickets found:\n\n");
            for (Ticket ticket : tickets) {
                result.append("ID: ").append(ticket.getId())
                        .append(" | Title: ").append(ticket.getTitle())
                        .append(" | Reporter: ").append(ticket.getReporter().getUsername())
                        .append(" | Status: ").append(ticket.getStatus().getName())
                        .append("\n");
            }

            JOptionPane.showMessageDialog(null, result.toString());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error searching tickets: " + e.getMessage());
        }
    }

    public void showTicketsByAssignee() {
        try {
            List<User> assignees = userController.getAssignees();
            if (assignees.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No assignees available.");
                return;
            }

            // Select assignee
            User[] assigneeArray = assignees.toArray(new User[0]);
            User selectedAssignee = (User) JOptionPane.showInputDialog(
                    null,
                    "Select assignee:",
                    "Tickets by Assignee",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    assigneeArray,
                    assigneeArray[0]
            );
            if (selectedAssignee == null) return;

            // Get tickets
            List<Ticket> tickets = ticketController.getTicketsByAssignee(selectedAssignee.getId());

            if (tickets.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No tickets assigned to " + selectedAssignee.getUsername());
                return;
            }

            // Display results
            StringBuilder result = new StringBuilder("Tickets assigned to " + selectedAssignee.getUsername() + ":\n\n");
            for (Ticket ticket : tickets) {
                result.append("ID: ").append(ticket.getId())
                        .append(" | Title: ").append(ticket.getTitle())
                        .append(" | Status: ").append(ticket.getStatus().getName())
                        .append(" | Category: ").append(ticket.getCategory().getName())
                        .append("\n");
            }

            JOptionPane.showMessageDialog(null, result.toString());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error getting tickets by assignee: " + e.getMessage());
        }
    }

    public void showTopCategories() {
        try {
            List<Map<String, Object>> topCategories = ticketController.getTopCategories(3);

            if (topCategories.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No categories with tickets found.");
                return;
            }

            StringBuilder result = new StringBuilder("Top 3 Categories by Ticket Count:\n\n");
            for (Map<String, Object> categoryData : topCategories) {
                result.append("Category: ").append(categoryData.get("categoryName"))
                        .append(" | Tickets: ").append(categoryData.get("ticketCount"))
                        .append("\n");
            }

            JOptionPane.showMessageDialog(null, result.toString());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error getting top categories: " + e.getMessage());
        }
    }
}