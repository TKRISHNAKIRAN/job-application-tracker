package com.kiran.jobtracker;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ApplicationRepository {
    public List<Application> findAll() throws SQLException {
        String sql = "SELECT * FROM applications ORDER BY applied_date DESC, id DESC";
        List<Application> applications = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                applications.add(map(result));
            }
        }
        return applications;
    }

    public void save(Application application) throws SQLException {
        String sql = """
                INSERT INTO applications
                (company, role, location, status, applied_date, interview_date, job_link, notes)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, application.company());
            statement.setString(2, application.role());
            statement.setString(3, application.location());
            statement.setString(4, application.status());
            statement.setDate(5, toSqlDate(application.appliedDate()));
            statement.setDate(6, toSqlDate(application.interviewDate()));
            statement.setString(7, application.jobLink());
            statement.setString(8, application.notes());
            statement.executeUpdate();
        }
    }

    public void updateStatus(long id, String status) throws SQLException {
        String sql = "UPDATE applications SET status = ? WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, status);
            statement.setLong(2, id);
            statement.executeUpdate();
        }
    }

    public void delete(long id) throws SQLException {
        String sql = "DELETE FROM applications WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);
            statement.executeUpdate();
        }
    }

    private Application map(ResultSet result) throws SQLException {
        return new Application(
                result.getLong("id"),
                result.getString("company"),
                result.getString("role"),
                result.getString("location"),
                result.getString("status"),
                toLocalDate(result.getDate("applied_date")),
                toLocalDate(result.getDate("interview_date")),
                result.getString("job_link"),
                result.getString("notes"));
    }

    private Date toSqlDate(java.time.LocalDate date) {
        return date == null ? null : Date.valueOf(date);
    }

    private java.time.LocalDate toLocalDate(Date date) {
        return date == null ? null : date.toLocalDate();
    }
}
