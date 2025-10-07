package dao.impl;

import config.DatabaseConfig;
import dao.StatusDao;
import domain.Status;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StatusDaoImpl implements StatusDao {

    @Override
    public List<Status> findAll() {
        List<Status> statuses = new ArrayList<>();
        String sql = "SELECT * FROM statuses ORDER BY id";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                statuses.add(new Status(
                        rs.getInt("id"),
                        rs.getString("name")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding all statuses", e);
        }

        return statuses;
    }

    @Override
    public Status findById(int id) {
        String sql = "SELECT * FROM statuses WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Status(
                            rs.getInt("id"),
                            rs.getString("name")
                    );
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding status by id", e);
        }

        return null;
    }

    @Override
    public Status findByName(String name) {
        String sql = "SELECT * FROM statuses WHERE name = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, name);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Status(
                            rs.getInt("id"),
                            rs.getString("name")
                    );
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding status by name", e);
        }

        return null;
    }
}