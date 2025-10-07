package dao.impl;

import config.DatabaseConfig;
import dao.TicketDao;
import domain.Ticket;
import domain.User;
import domain.Category;
import domain.Status;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TicketDaoImpl implements TicketDao {

    @Override
    public void create(Ticket ticket) {
        String sql = "INSERT INTO tickets (title, description, reporter_id, category_id, status_id, created_at) " +
                "VALUES (?, ?, ?, ?, ?, NOW())";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, ticket.getTitle());
            stmt.setString(2, ticket.getDescription());
            stmt.setInt(3, ticket.getReporter().getId());
            stmt.setInt(4, ticket.getCategory().getId());
            stmt.setInt(5, ticket.getStatus().getId());
            stmt.executeUpdate();

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    ticket.setId(generatedKeys.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error creating ticket", e);
        }
    }

    @Override
    public void update(Ticket ticket) {
        String sql = "UPDATE tickets SET title = ?, description = ?, assignee_id = ?, " +
                "category_id = ?, status_id = ?, updated_at = NOW() WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, ticket.getTitle());
            stmt.setString(2, ticket.getDescription());
            if (ticket.getAssignee() != null) {
                stmt.setInt(3, ticket.getAssignee().getId());
            } else {
                stmt.setNull(3, Types.INTEGER);
            }
            stmt.setInt(4, ticket.getCategory().getId());
            stmt.setInt(5, ticket.getStatus().getId());
            stmt.setInt(6, ticket.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error updating ticket", e);
        }
    }

    @Override
    public Ticket findById(int id) {
        String sql = "SELECT t.*, u_reporter.username as reporter_username, u_assignee.username as assignee_username, " +
                "c.name as category_name, s.name as status_name " +
                "FROM tickets t " +
                "LEFT JOIN users u_reporter ON t.reporter_id = u_reporter.id " +
                "LEFT JOIN users u_assignee ON t.assignee_id = u_assignee.id " +
                "JOIN categories c ON t.category_id = c.id " +
                "JOIN statuses s ON t.status_id = s.id " +
                "WHERE t.id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapTicketFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding ticket by id", e);
        }

        return null;
    }

    @Override
    public List<Ticket> findAll() {
        List<Ticket> tickets = new ArrayList<>();
        String sql = "SELECT t.*, u_reporter.username as reporter_username, u_assignee.username as assignee_username, " +
                "c.name as category_name, s.name as status_name " +
                "FROM tickets t " +
                "LEFT JOIN users u_reporter ON t.reporter_id = u_reporter.id " +
                "LEFT JOIN users u_assignee ON t.assignee_id = u_assignee.id " +
                "JOIN categories c ON t.category_id = c.id " +
                "JOIN statuses s ON t.status_id = s.id " +
                "ORDER BY t.created_at DESC";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                tickets.add(mapTicketFromResultSet(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding all tickets", e);
        }

        return tickets;
    }

    @Override
    public List<Ticket> findByAssignee(int assigneeId) {
        List<Ticket> tickets = new ArrayList<>();
        String sql = "SELECT t.*, u_reporter.username as reporter_username, u_assignee.username as assignee_username, " +
                "c.name as category_name, s.name as status_name " +
                "FROM tickets t " +
                "LEFT JOIN users u_reporter ON t.reporter_id = u_reporter.id " +
                "LEFT JOIN users u_assignee ON t.assignee_id = u_assignee.id " +
                "JOIN categories c ON t.category_id = c.id " +
                "JOIN statuses s ON t.status_id = s.id " +
                "WHERE t.assignee_id = ? " +
                "ORDER BY t.created_at DESC";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, assigneeId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    tickets.add(mapTicketFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding tickets by assignee", e);
        }

        return tickets;
    }

    @Override
    public List<Ticket> findByStatusAndCategory(String status, String category) {
        List<Ticket> tickets = new ArrayList<>();
        String sql = "SELECT t.*, u_reporter.username as reporter_username, u_assignee.username as assignee_username, " +
                "c.name as category_name, s.name as status_name " +
                "FROM tickets t " +
                "LEFT JOIN users u_reporter ON t.reporter_id = u_reporter.id " +
                "LEFT JOIN users u_assignee ON t.assignee_id = u_assignee.id " +
                "JOIN categories c ON t.category_id = c.id " +
                "JOIN statuses s ON t.status_id = s.id " +
                "WHERE s.name = ? AND c.name = ? " +
                "ORDER BY t.created_at DESC";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);
            stmt.setString(2, category);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    tickets.add(mapTicketFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding tickets by status and category", e);
        }

        return tickets;
    }

    @Override
    public List<Map<String, Object>> getTopCategories(int limit) {
        List<Map<String, Object>> topCategories = new ArrayList<>();
        String sql = "SELECT c.name as category_name, COUNT(t.id) as ticket_count " +
                "FROM categories c " +
                "LEFT JOIN tickets t ON c.id = t.category_id " +
                "GROUP BY c.id, c.name " +
                "ORDER BY ticket_count DESC " +
                "LIMIT ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, limit);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Map<String, Object> categoryData = new HashMap<>();
                    categoryData.put("categoryName", rs.getString("category_name"));
                    categoryData.put("ticketCount", rs.getInt("ticket_count"));
                    topCategories.add(categoryData);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error getting top categories", e);
        }

        return topCategories;
    }

    @Override
    public void addComment(int ticketId, String comment, int authorId) {
        String sql = "INSERT INTO comments (content, author_id, ticket_id, created_at) VALUES (?, ?, ?, NOW())";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, comment);
            stmt.setInt(2, authorId);
            stmt.setInt(3, ticketId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error adding comment", e);
        }
    }

    private Ticket mapTicketFromResultSet(ResultSet rs) throws SQLException {
        Ticket ticket = new Ticket();
        ticket.setId(rs.getInt("id"));
        ticket.setTitle(rs.getString("title"));
        ticket.setDescription(rs.getString("description"));
        ticket.setCreatedAt(rs.getTimestamp("created_at"));
        ticket.setUpdatedAt(rs.getTimestamp("updated_at"));

        // Reporter
        User reporter = new User();
        reporter.setId(rs.getInt("reporter_id"));
        reporter.setUsername(rs.getString("reporter_username"));
        ticket.setReporter(reporter);

        // Assignee (if exists)
        if (rs.getString("assignee_username") != null) {
            User assignee = new User();
            assignee.setId(rs.getInt("assignee_id"));
            assignee.setUsername(rs.getString("assignee_username"));
            ticket.setAssignee(assignee);
        }

        // Category
        Category category = new Category();
        category.setId(rs.getInt("category_id"));
        category.setName(rs.getString("category_name"));
        ticket.setCategory(category);

        // Status
        Status status = new Status();
        status.setId(rs.getInt("status_id"));
        status.setName(rs.getString("status_name"));
        ticket.setStatus(status);

        return ticket;
    }
}