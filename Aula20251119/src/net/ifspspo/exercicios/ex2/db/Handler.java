package net.ifspspo.exercicios.ex2.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import net.ifspspo.exercicios.ex2.db.models.Jogo;

public class Handler {
    private static final String CON_URL = "jdbc:sqlite:jogos.db";
    
    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(CON_URL);
    }

    public static void criarTabela() {
        try (Connection con = connect();
             Statement stmt = con.createStatement()) {
            final String STATEMENT_STRING = "CREATE TABLE IF NOT EXISTS " + Jogo.getTableName() + " (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        Jogo.getNomeFieldName() + " TEXT NOT NULL, " +
                        Jogo.getDesenvolvedorFieldName() + " TEXT NOT NULL, " +
                        Jogo.getPlataformaFieldName() + " TEXT NOT NULL, " +
                        Jogo.getCopiasVendidasFieldName() + " INTEGER NOT NULL" +
                    ")";
            stmt.execute(STATEMENT_STRING);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String inserirRegistro(Jogo jogo) throws SQLException {
        final String STMT_STRING = "INSERT INTO %s (%s,%s,%s,%s) VALUES (?,?,?,?)".formatted(
            Jogo.getTableName(),
            Jogo.getNomeFieldName(),
            Jogo.getDesenvolvedorFieldName(),
            Jogo.getPlataformaFieldName(),
            Jogo.getCopiasVendidasFieldName()
        );

        criarTabela();

        try (Connection con = connect();
             PreparedStatement stmt = con.prepareStatement(STMT_STRING)) {
            
            stmt.setString(1, jogo.getNome());
            stmt.setString(2, jogo.getDesenvolvedor());
            stmt.setString(3, jogo.getplataforma());
            stmt.setInt(4, jogo.getCopiasVendidas());

            stmt.execute();
            
            return "Dados inseridos com sucesso!";

        } catch (SQLException e) {
            throw new SQLException(e);
        }
    }
}
