package domain;

import java.util.Date;
import java.util.List;

public class Ticket {
    private int id;
    private String title;
    private String description;
    private User reporter;
    private User assignee;
    private Category category;
    private Status status;
    private Date createdAt;
    private Date updatedAt;
    private List<Comment> comments;

    public Ticket() {}

    public Ticket(int id, String title, String description, User reporter,
                  Category category, Status status, Date createdAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.reporter = reporter;
        this.category = category;
        this.status = status;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public User getReporter() { return reporter; }
    public void setReporter(User reporter) { this.reporter = reporter; }

    public User getAssignee() { return assignee; }
    public void setAssignee(User assignee) { this.assignee = assignee; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }

    public Date getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Date updatedAt) { this.updatedAt = updatedAt; }

    public List<Comment> getComments() { return comments; }
    public void setComments(List<Comment> comments) { this.comments = comments; }
}