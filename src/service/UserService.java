package service;

import dao.UserDao;
import dao.impl.UserDaoImpl;
import domain.User;
import java.util.List;

public class UserService {
    private UserDao userDao;

    public UserService() {
        this.userDao = new UserDaoImpl();
    }

    public void createUser(String username, String email, String role) {
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setRole(role);
        userDao.create(user);
    }

    public List<User> getAllUsers() {
        return userDao.findAll();
    }

    public List<User> getUsersByRole(String role) {
        return userDao.findByRole(role);
    }

    public User getUserById(int id) {
        return userDao.findById(id);
    }
}