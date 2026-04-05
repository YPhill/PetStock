package br.com.casaracao.dao;

import br.com.casaracao.connection.Conexao;
import br.com.casaracao.model.Contato;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContatoDAO {

    // Inserir
    public int inserir(Contato c) {

        String sql = "INSERT INTO contato (Telefone, Celular, Email) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            // Preenchendo os valores do contato
            stmt.setString(1, c.getTelefone());
            stmt.setString(2, c.getCelular());
            stmt.setString(3, c.getEmail());

            stmt.executeUpdate();

            // Recupera o ID gerado no banco
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1); // IDContato gerado automaticamente
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1; // erro
    }

    // Atualizar
    public void atualizar(Contato c) {

        String sql = "UPDATE contato SET Telefone=?, Celular=?, Email=? WHERE ID_Contato=?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Atualizando os campos
            stmt.setString(1, c.getTelefone());
            stmt.setString(2, c.getCelular());
            stmt.setString(3, c.getEmail());
            stmt.setInt(4, c.getIdContato());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Deletar
    public void deletar(int id) {

        String sql = "DELETE FROM contato WHERE ID_Contato=?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Buscar
    public Contato buscarPorId(int id) {

        String sql = "SELECT * FROM contato WHERE ID_Contato=?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // Montando o objeto contato
                Contato c = new Contato();
                c.setIdContato(rs.getInt("ID_Contato"));
                c.setTelefone(rs.getString("Telefone"));
                c.setCelular(rs.getString("Celular"));
                c.setEmail(rs.getString("Email"));
                return c;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null; // não encontrado
    }

    // Listar
    public List<Contato> listar() {

        List<Contato> lista = new ArrayList<>();
        String sql = "SELECT * FROM contato";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            // Percorre todos os registros da tabela
            while (rs.next()) {
                Contato c = new Contato();
                c.setIdContato(rs.getInt("ID_Contato"));
                c.setTelefone(rs.getString("Telefone"));
                c.setCelular(rs.getString("Celular"));
                c.setEmail(rs.getString("Email"));
                lista.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}
