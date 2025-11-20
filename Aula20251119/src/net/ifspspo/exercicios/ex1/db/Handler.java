package net.ifspspo.exercicios.ex1.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class Handler {
    private static final String CON_URL = "jdbc:sqlite:cadastro.db";
    
    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(CON_URL);
    }

    public static void criarTabela() {
        try (Connection con = connect();
             Statement stmt = con.createStatement()) {
            final String STATEMENT_STRING = """
                    CREATE TABLE IF NOT EXISTS pessoas (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        nome TEXT NOT NULL,
                        idade INTEGER NOT NULL,
                        email TEXT NOT NULL,
                        telefone TEXT NOT NULL
                    )
                    """;
            stmt.execute(STATEMENT_STRING);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String inserirRegistro(String nome, int idade, String email, String telefone) throws SQLException {
        criarTabela();

        try (Connection con = connect();
             PreparedStatement stmt = con.prepareStatement("INSERT INTO pessoas (nome,idade,email,telefone) VALUES (?,?,?,?)")) {
            
            stmt.setString(1, nome);
            stmt.setInt(2, idade);
            stmt.setString(3, email);
            stmt.setString(4, telefone);

            stmt.execute();
            
            return "Dados inseridos com sucesso!";

        } catch (SQLException e) {
            throw new SQLException(e);
        }
    }
}
