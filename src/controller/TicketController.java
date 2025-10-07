package controller;

import service.TicketService;
import domain.Ticket;
import domain.Category;
import domain.Status;
import java.util.List;
import java.util.Map;

public class TicketController {
    private TicketService ticketService;

    public TicketController() {
        this.ticketService = new TicketService();
    }

    public void createTicket(String title, String description, int reporterId, int categoryId) {
        ticketService.createTicket(title, description, reporterId, categoryId);
    }

    public void assignTicket(int ticketId, int assigneeId) {
        ticketService.assignTicket(ticketId, assigneeId);
    }

    public void changeTicketStatus(int ticketId, String statusName) {
        ticketService.changeTicketStatus(ticketId, statusName);
    }

    public List<Ticket> getAllTickets() {
        return ticketService.getAllTickets();
    }

    public List<Ticket> getTicketsByAssignee(int assigneeId) {
        return ticketService.getTicketsByAssignee(assigneeId);
    }

    public List<Ticket> getTicketsByStatusAndCategory(String status, String category) {
        return ticketService.getTicketsByStatusAndCategory(status, category);
    }

    public List<Map<String, Object>> getTopCategories(int limit) {
        return ticketService.getTopCategories(limit);
    }

    public void addComment(int ticketId, String comment, int authorId) {
        ticketService.addComment(ticketId, comment, authorId);
    }

    public List<Category> getAllCategories() {
        return ticketService.getAllCategories();
    }

    public List<Status> getAllStatuses() {
        return ticketService.getAllStatuses();
    }

    public Ticket getTicketById(int id) {
        return ticketService.getTicketById(id);
    }
}