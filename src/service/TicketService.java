package service;

import dao.TicketDao;
import dao.CategoryDao;
import dao.StatusDao;
import dao.UserDao;
import dao.impl.TicketDaoImpl;
import dao.impl.CategoryDaoImpl;
import dao.impl.StatusDaoImpl;
import dao.impl.UserDaoImpl;
import domain.Ticket;
import domain.User;
import domain.Category;
import domain.Status;
import java.util.List;
import java.util.Map;

public class TicketService {
    private TicketDao ticketDao;
    private CategoryDao categoryDao;
    private StatusDao statusDao;
    private UserDao userDao;

    public TicketService() {
        this.ticketDao = new TicketDaoImpl();
        this.categoryDao = new CategoryDaoImpl();
        this.statusDao = new StatusDaoImpl();
        this.userDao = new UserDaoImpl();
    }

    public void createTicket(String title, String description, int reporterId, int categoryId) {
        User reporter = userDao.findById(reporterId);
        Category category = categoryDao.findById(categoryId);
        Status openStatus = statusDao.findByName("Open");

        if (reporter == null || category == null || openStatus == null) {
            throw new RuntimeException("Invalid reporter, category or status");
        }

        Ticket ticket = new Ticket();
        ticket.setTitle(title);
        ticket.setDescription(description);
        ticket.setReporter(reporter);
        ticket.setCategory(category);
        ticket.setStatus(openStatus);

        ticketDao.create(ticket);
    }

    public void assignTicket(int ticketId, int assigneeId) {
        Ticket ticket = ticketDao.findById(ticketId);
        User assignee = userDao.findById(assigneeId);

        if (ticket == null || assignee == null) {
            throw new RuntimeException("Ticket or assignee not found");
        }

        ticket.setAssignee(assignee);
        ticketDao.update(ticket);
    }

    public void changeTicketStatus(int ticketId, String statusName) {
        Ticket ticket = ticketDao.findById(ticketId);
        Status status = statusDao.findByName(statusName);

        if (ticket == null || status == null) {
            throw new RuntimeException("Ticket or status not found");
        }

        ticket.setStatus(status);
        ticketDao.update(ticket);
    }

    public List<Ticket> getAllTickets() {
        return ticketDao.findAll();
    }

    public List<Ticket> getTicketsByAssignee(int assigneeId) {
        return ticketDao.findByAssignee(assigneeId);
    }

    public List<Ticket> getTicketsByStatusAndCategory(String status, String category) {
        return ticketDao.findByStatusAndCategory(status, category);
    }

    public List<Map<String, Object>> getTopCategories(int limit) {
        return ticketDao.getTopCategories(limit);
    }

    public void addComment(int ticketId, String comment, int authorId) {
        ticketDao.addComment(ticketId, comment, authorId);
    }

    public List<Category> getAllCategories() {
        return categoryDao.findAll();
    }

    public List<Status> getAllStatuses() {
        return statusDao.findAll();
    }

    public Ticket getTicketById(int id) {
        return ticketDao.findById(id);
    }
}