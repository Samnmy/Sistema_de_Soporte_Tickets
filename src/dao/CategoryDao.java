package dao;

import domain.Category;
import java.util.List;

public interface CategoryDao {
    List<Category> findAll();
    Category findById(int id);
    Category findByName(String name);
}