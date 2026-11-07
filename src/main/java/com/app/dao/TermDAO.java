package com.app.dao;

import com.app.entity.Term;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class TermDAO {
    public void createTerm(Term term) {
        String sql = "insert into Term (session_id, term_name, start_date, end_date, "
                + "is_current, created_at, updated_at) values (?, ?, ?, ?, ?, now(), null)";
        try (Connection connection = DBConnect.connect();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setInt(1, term.getSessionId());
            statement.setString(2, term.getTermName().name());
            statement.setDate(3, Date.valueOf(term.getStartDate()));
            statement.setDate(4, Date.valueOf(term.getEndDate()));
            statement.setBoolean(5, term.getCurrent());
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) term.setTermId(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Term getById(int id) {
        String sql = "select * from Term where term_id = ?";
        try (Connection connection = DBConnect.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next() ? mapRow(resultSet) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Term getTermByID(int id) {
        return getById(id);
    }

    public List<Term> getAll() {
        String sql = "select * from Term";
        List<Term> terms = new ArrayList<>();
        try (Connection connection = DBConnect.connect();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                terms.add(mapRow(resultSet));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return terms;
    }

    public List<Term> getAllTerm() {
        return getAll();
    }

    public void updateTerm(Term term) {
        String sql = "update Term set session_id = ?, term_name = ?, start_date = ?, "
                + "end_date = ?, is_current = ?, updated_at = now() where term_id = ?";
        try (Connection connection = DBConnect.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, term.getSessionId());
            statement.setString(2, term.getTermName().name());
            statement.setDate(3, Date.valueOf(term.getStartDate()));
            statement.setDate(4, Date.valueOf(term.getEndDate()));
            statement.setBoolean(5, term.getCurrent());
            statement.setInt(6, term.getTermId());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void update(Term term) {
        updateTerm(term);
    }

    public void deleteTerm(int id) {
        String sql = "delete from Term where term_id = ?";
        try (Connection connection = DBConnect.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void delete(int id) {
        deleteTerm(id);
    }

    private Term mapRow(ResultSet resultSet) throws SQLException {
        Term term = new Term();
        term.setTermId(resultSet.getInt("term_id"));
        term.setSessionId(resultSet.getInt("session_id"));
        term.setTermName(Term.TermName.valueOf(resultSet.getString("term_name")));
        term.setStartDate(resultSet.getDate("start_date").toLocalDate());
        term.setEndDate(resultSet.getDate("end_date").toLocalDate());
        term.setCurrent(resultSet.getBoolean("is_current"));

        Timestamp createdAt = resultSet.getTimestamp("created_at");
        if (createdAt != null) {
            term.setCreatedAt(createdAt.toLocalDateTime());
        }
        Timestamp updatedAt = resultSet.getTimestamp("updated_at");
        if (updatedAt != null) {
            term.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        return term;
    }
}
