package main.java.br.com.board;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DatabaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/board_manager";
    private static final String USER = "seuUSUARIO";           // USER
    private static final String PASSWORD = "suaSENHA"; // substitua pela sua senha

    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            return conn;
        } catch (SQLException e) {
            System.out.println("❌ Erro ao conectar ao banco: " + e.getMessage());
            return null;
        }
    }

    // Opcional: teste rápido
    public static void main(String[] args) {
        if (getConnection() != null) {
            System.out.println("✅ Conexão bem-sucedida com o MySQL!");
        }
    }
}