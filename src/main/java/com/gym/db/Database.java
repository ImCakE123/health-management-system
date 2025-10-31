package com.gym.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {
    private static final String DB_URL = "jdbc:sqlite:health_gym.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    public static void initialize() {
        try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {
            statement.executeUpdate("PRAGMA foreign_keys = ON");

            statement.executeUpdate(
                "CREATE TABLE IF NOT EXISTS membership_plans (" +
                " id INTEGER PRIMARY KEY AUTOINCREMENT," +
                " name TEXT NOT NULL UNIQUE," +
                " duration_months INTEGER NOT NULL," +
                " price REAL NOT NULL," +
                " description TEXT" +
                ")"
            );

            statement.executeUpdate(
                "CREATE TABLE IF NOT EXISTS members (" +
                " id INTEGER PRIMARY KEY AUTOINCREMENT," +
                " full_name TEXT NOT NULL," +
                " phone TEXT," +
                " email TEXT," +
                " plan_id INTEGER," +
                " start_date TEXT," +
                " end_date TEXT," +
                " FOREIGN KEY(plan_id) REFERENCES membership_plans(id) ON DELETE SET NULL" +
                ")"
            );

            statement.executeUpdate(
                "CREATE TABLE IF NOT EXISTS payments (" +
                " id INTEGER PRIMARY KEY AUTOINCREMENT," +
                " member_id INTEGER NOT NULL," +
                " amount REAL NOT NULL," +
                " paid_on TEXT NOT NULL," +
                " method TEXT," +
                " note TEXT," +
                " FOREIGN KEY(member_id) REFERENCES members(id) ON DELETE CASCADE" +
                ")"
            );

            // Seed default membership plans (idempotent)
            statement.executeUpdate(
                "INSERT OR IGNORE INTO membership_plans(name, duration_months, price, description) " +
                "VALUES ('Annual', 12, 10000, '1 year membership')," +
                "('Half-Yearly', 6, 5500, '6 months membership')"
            );
        } catch (SQLException e) {
            throw new RuntimeException("Failed to initialize database", e);
        }
    }
}


