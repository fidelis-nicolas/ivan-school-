package com.app.dao;

import com.app.entity.Guardian;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GuardianDAO {
    public void createGuardian(Guardian guardian) {
        String sql = "insert into `guardian` (user_id, first_name, last_name, relationship, email, phone, address, created_at, updated_at) values (?, ?, ?, ?, ?, ?, ?, now(), null)";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setObject(1, guardian.getUserId());
            preparedStatement.setString(2, guardian.getFirstName());
            preparedStatement.setString(3, guardian.getLastName());
            preparedStatement.setString(4, guardian.getRelationship());
            preparedStatement.setString(5, guardian.getEmail());
            preparedStatement.setString(6, guardian.getPhone());
            preparedStatement.setString(7, guardian.getAddress());
            preparedStatement.executeUpdate();
            try (ResultSet keys = preparedStatement.getGeneratedKeys()) {
                if (keys.next()) guardian.setGuardianId(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Guardian getById(int id) {
        String sql = "select * from `guardian` where guardian_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next() ? mapRow(resultSet) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteGuardian(int id) {
        String sql = "delete from `guardian` where guardian_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateGuardian(Guardian guardian) {
        String sql = "update `guardian` set user_id = ?, first_name = ?, last_name = ?, relationship = ?, email = ?, phone = ?, address = ?, updated_at = now() where guardian_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setObject(1, guardian.getUserId());
            preparedStatement.setString(2, guardian.getFirstName());
            preparedStatement.setString(3, guardian.getLastName());
            preparedStatement.setString(4, guardian.getRelationship());
            preparedStatement.setString(5, guardian.getEmail());
            preparedStatement.setString(6, guardian.getPhone());
            preparedStatement.setString(7, guardian.getAddress());
            preparedStatement.setInt(8, guardian.getGuardianId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Guardian> getAll() {
        String sql = "select * from `guardian`";
        List<Guardian> results = new ArrayList<>();
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) {
                results.add(mapRow(resultSet));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return results;
    }

    private Guardian mapRow(ResultSet resultSet) throws SQLException {
        Guardian guardian = new Guardian();
        guardian.setGuardianId((Integer) resultSet.getObject("guardian_id"));
        guardian.setUserId((Integer) resultSet.getObject("user_id"));
        guardian.setFirstName(resultSet.getString("first_name"));
        guardian.setLastName(resultSet.getString("last_name"));
        guardian.setRelationship(resultSet.getString("relationship"));
        guardian.setEmail(resultSet.getString("email"));
        guardian.setPhone(resultSet.getString("phone"));
        guardian.setAddress(resultSet.getString("address"));
        if (resultSet.getTimestamp("created_at") != null) {
            guardian.setCreatedAt(resultSet.getTimestamp("created_at").toLocalDateTime());
        }
        if (resultSet.getTimestamp("updated_at") != null) {
            guardian.setUpdatedAt(resultSet.getTimestamp("updated_at").toLocalDateTime());
        }
        return guardian;
    }
}
