package dao;

import domain.Ticket;
import java.util.List;
import java.util.Map;

public interface TicketDao {
    void create(Ticket ticket);
    void update(Ticket ticket);
    Ticket findById(int id);
    List<Ticket> findAll();
    List<Ticket> findByAssignee(int assigneeId);
    List<Ticket> findByStatusAndCategory(String status, String category);
    List<Map<String, Object>> getTopCategories(int limit);
    void addComment(int ticketId, String comment, int authorId);
}