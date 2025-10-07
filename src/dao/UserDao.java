package dao;

import domain.User;
import java.util.List;

public interface UserDao {
    void create(User user);
    List<User> findAll();
    User findById(int id);
    List<User> findByRole(String role);
    User findByUsername(String username);
}