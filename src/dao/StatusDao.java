package dao;

import domain.Status;
import java.util.List;

public interface StatusDao {
    List<Status> findAll();
    Status findById(int id);
    Status findByName(String name);
}