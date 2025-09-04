package main.java.br.com.board.dao;

import main.java.br.com.board.DatabaseConnection;
import main.java.br.com.board.model.Board;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BoardDAO {

    public void createBoard(String name) {
        String sql = "INSERT INTO boards (name) VALUES (?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.executeUpdate();
            System.out.println("✅ Board criado com sucesso!");
        } catch (SQLException e) {
            System.err.println("❌ Erro ao criar board: " + e.getMessage());
        }
    }

    public List<Board> getAllBoards() {
        List<Board> boards = new ArrayList<>();
        String sql = "SELECT * FROM boards";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                boards.add(new Board(rs.getInt("id"), rs.getString("name")));
            }
        } catch (SQLException e) {
            System.err.println("❌ Erro ao buscar boards: " + e.getMessage());
        }
        return boards;
    }

    public void deleteBoard(int id) {
        String sql = "DELETE FROM boards WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Board excluído com sucesso!");
            } else {
                System.out.println("⚠ Board não encontrado.");
            }
        } catch (SQLException e) {
            System.err.println("❌ Erro ao excluir board: " + e.getMessage());
        }
    }
}
