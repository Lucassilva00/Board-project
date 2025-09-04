package main.java.br.com.board.dao;

import main.java.br.com.board.DatabaseConnection;
import main.java.br.com.board.model.Task;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskDAO {

    public void createTask(String title, String description, int boardId) {
        String sql = "INSERT INTO tasks (title, description, board_id) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, title);
            stmt.setString(2, description);
            stmt.setInt(3, boardId);
            stmt.executeUpdate();
            System.out.println("✅ Tarefa criada com sucesso!");
        } catch (SQLException e) {
            System.err.println("❌ Erro ao criar tarefa: " + e.getMessage());
        }
    }

    public List<Task> getTasksByBoard(int boardId) {
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT * FROM tasks WHERE board_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, boardId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                tasks.add(new Task(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("status"),
                        rs.getInt("board_id")
                ));
            }
        } catch (SQLException e) {
            System.err.println("❌ Erro ao buscar tarefas: " + e.getMessage());
        }
        return tasks;
    }

    public void updateTaskStatus(int taskId, String newStatus) {
        String sql = "UPDATE tasks SET status = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newStatus);
            stmt.setInt(2, taskId);
            stmt.executeUpdate();
            System.out.println("✅ Status atualizado!");
        } catch (SQLException e) {
            System.err.println("❌ Erro ao atualizar status: " + e.getMessage());
        }
    }
}
