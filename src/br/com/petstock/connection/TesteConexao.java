package br.com.petstock.connection;

public class TesteConexao {
    // Tentando conexão
    public static void main(String[] args) {
        try {
            try (java.sql.Connection c = Conexao.conectar()) {
                System.out.println("? Conectado ao banco com sucesso!");
            }
        } catch (Exception e) {
            System.out.println("? ERRO: " + e.getMessage());
        }
    }
}
