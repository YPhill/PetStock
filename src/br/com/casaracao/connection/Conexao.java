package br.com.casaracao.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    
    // URL com o MySQL local
    private static final String URL = "jdbc:mysql://localhost:3306/petstock";
    private static final String USUARIO = "root";
    private static final String SENHA = "Pqsc@2004";

    // Método que realmente cria a conexão com o banco
    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }

    // Método de conexão
    public static Connection getConexao() {
        try {
            return conectar();
        } catch (SQLException e) {
            // Caso dê erro, jogamos como RuntimeException para aparecer o erro claramente
            throw new RuntimeException("Erro ao obter conexão: " + e.getMessage(), e);
        }
    }
}
