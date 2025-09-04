# **Board Manager** 🗂️

Um sistema simples de **gerenciamento de boards e tarefas**, desenvolvido em **Java** com persistência de dados em **MySQL**.  
O projeto funciona no terminal, permitindo criar boards, gerenciar tarefas e atualizar seus status, semelhante a um **Kanban**.

---

## **Funcionalidades**
- Criar novos **boards**.
- Listar todos os boards cadastrados.
- Excluir boards (com exclusão automática das tarefas relacionadas).
- Gerenciar tarefas dentro de um board:
    - Criar tarefas com título e descrição.
    - Listar tarefas do board.
    - Atualizar status (`TODO`, `DOING`, `DONE`).

---

## **Tecnologias Utilizadas**
- **Java 17+**
- **MySQL 8.0+**
- **JDBC** para conexão com o banco
- **Maven** para gerenciamento de dependências

---

## **Instalação e Configuração**

### **1. Clonar o repositório**
```bash
git clone https://github.com/seu-usuario/board-manager.git
cd board-manager
```

### **2. Configurar o Banco de Dados MySQL**

Acesse seu MySQL e execute o seguinte script para criar o banco e as tabelas:

```sql
CREATE DATABASE board_manager;

USE board_manager;

CREATE TABLE boards (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE tasks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    description TEXT,
    status ENUM('TODO', 'DOING', 'DONE') DEFAULT 'TODO',
    board_id INT,
    FOREIGN KEY (board_id) REFERENCES boards(id) ON DELETE CASCADE
);

```

### **3. Configurar credenciais do banco**

No arquivo `src/main/java/br/com/board/DatabaseConnection`, configure seu MySQL com as credenciais do seu ambiente:

```properties
private static final String URL = "jdbc:mysql://localhost:3306/board_manager";
private static final String USER = "seuUSUARIO";
private static final String PASSWORD = "suaSENHA";

```

### **4. Rodar o projeto**

Compile e execute a classe principal `App.java` usando sua IDE favorita.

Por exemplo, no IntelliJ IDEA:
1. Abra o projeto.
2. Navegue até `src/main/java/.../App.java`.
3. Clique com o botão direito na classe e selecione **Run 'App.main()'**.

#####  Observação: Certifique-se de que o MySQL esteja em execução antes de rodar o projeto.

## **Sistema na prática**

### **Menu do Sistema**

=== GERENCIADOR DE BOARDS ===  
1 - Criar novo board  
2 - Selecionar board  
3 - Excluir board  
4 - Listar boards  
0 - Sair  


Ao selecionar um board, você acessará o menu de gestão de tarefas:

=== GERENCIAR TAREFAS ===  

1 - Criar tarefa  
2 - Listar tarefas  
3 - Atualizar status  
0 - Voltar  

---

### **Exemplo de Uso**

=== GERENCIADOR DE BOARDS ===  
1 - Criar novo board  
2 - Selecionar board  
3 - Excluir board  
4 - Listar boards  
0 - Sair  
Escolha uma opção: 1  
Digite o nome do board: Desenvolvimento Back-end  
✅ Board criado com sucesso!


---

### **Melhorias Futuras**
- Interface gráfica (JavaFX ou React + Spring Boot).
- Exportação dos dados em CSV/Excel.
- Autenticação de usuários para gerenciar boards pessoais.
