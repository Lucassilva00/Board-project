package main.java.br.com.board.model;

public class Task {

    private int id;
    private String title;
    private String description;
    private String status;
    private int boardId;

    public Task() {}

    public Task(int id, String title, String description, String status, int boardId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.boardId = boardId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getBoardId() { return boardId; }
    public void setBoardId(int boardId) { this.boardId = boardId; }

    @Override
    public String toString() {
        return "[" + id + "] " + title + " (" + status + ")";
    }
}
