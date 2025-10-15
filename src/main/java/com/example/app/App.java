package com.example.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class App {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:users.db";

        try (Connection conn = DriverManager.getConnection(url)) {
            if (conn != null) {
                System.out.println("✅ Conectado ao banco de dados SQLite!");

                Statement stmt = conn.createStatement();
                String createTable = "CREATE TABLE IF NOT EXISTS users (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "name TEXT NOT NULL, " +
                        "email TEXT NOT NULL UNIQUE)";
                stmt.execute(createTable);

                stmt.execute("INSERT INTO users (name, email) VALUES ('Alice', 'alice@email.com')");
                stmt.execute("INSERT INTO users (name, email) VALUES ('Bob', 'bob@email.com')");

                ResultSet rs = stmt.executeQuery("SELECT * FROM users");
                while (rs.next()) {
                    System.out.println("ID: " + rs.getInt("id") +
                            " | Nome: " + rs.getString("name") +
                            " | Email: " + rs.getString("email"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
        }
    }
}
