package main.java.br.com.board;


import main.java.br.com.board.dao.BoardDAO;
import main.java.br.com.board.dao.TaskDAO;
import main.java.br.com.board.model.Board;
import main.java.br.com.board.model.Task;

import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BoardDAO boardDAO = new BoardDAO();
        TaskDAO taskDAO = new TaskDAO();

        while (true) {
            System.out.println("\n=== GERENCIADOR DE BOARDS ===");
            System.out.println("1 - Criar novo board");
            System.out.println("2 - Selecionar board");
            System.out.println("3 - Excluir board");
            System.out.println("4 - Listar boards");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome do board: ");
                    String name = sc.nextLine();
                    boardDAO.createBoard(name);
                    break;
                case 2:
                    List<Board> boards = boardDAO.getAllBoards();
                    if (boards.isEmpty()) {
                        System.out.println("⚠ Nenhum board encontrado.");
                        break;
                    }
                    System.out.println("Selecione um board:");
                    for (Board b : boards) System.out.println(b);
                    int boardId = sc.nextInt();
                    sc.nextLine();
                    manageTasks(sc, taskDAO, boardId);
                    break;
                case 3:
                    List<Board> boardsToDelete = boardDAO.getAllBoards();
                    for (Board b : boardsToDelete) System.out.println(b);
                    System.out.print("Digite o ID do board a excluir: \n");
                    int deleteId = sc.nextInt();
                    boardDAO.deleteBoard(deleteId);
                    break;
                case 4:
                    boardDAO.getAllBoards().forEach(System.out::println);
                    break;
                case 0:
                    System.out.println("Saindo...");
                    System.exit(0);
                default:
                    System.out.println("⚠ Opção inválida!");
            }
        }
    }

    private static void manageTasks(Scanner sc, TaskDAO taskDAO, int boardId) {
        while (true) {
            System.out.println("\n=== GERENCIAR TAREFAS ===");
            System.out.println("1 - Criar tarefa");
            System.out.println("2 - Listar tarefas");
            System.out.println("3 - Atualizar status");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Título: ");
                    String title = sc.nextLine();
                    System.out.print("Descrição: ");
                    String desc = sc.nextLine();
                    taskDAO.createTask(title, desc, boardId);
                    break;
                case 2:
                    List<Task> tasks = taskDAO.getTasksByBoard(boardId);
                    tasks.forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("ID da tarefa: ");
                    int taskId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Novo status (TODO, DOING, DONE): ");
                    String status = sc.nextLine().toUpperCase();
                    taskDAO.updateTaskStatus(taskId, status);
                    break;
                case 0:
                    return;
                default:
                    System.out.println("⚠ Opção inválida!");
            }
        }
    }
}
