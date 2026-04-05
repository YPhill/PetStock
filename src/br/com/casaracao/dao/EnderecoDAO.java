package br.com.casaracao.dao;

import br.com.casaracao.connection.Conexao;
import br.com.casaracao.model.Endereco;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnderecoDAO {

    // inserir
    public int inserir(Endereco e) {
        String sql = "INSERT INTO endereco (Rua, Cidade, Estado, CEP) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            // Preenche os dados do endereço
            stmt.setString(1, e.getRua());
            stmt.setString(2, e.getCidade());
            stmt.setString(3, e.getEstado());
            stmt.setString(4, e.getCep());

            stmt.executeUpdate();

            // Recupera o ID gerado automaticamente
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return -1; // erro ao inserir
    }

    // Atualizar
    public void atualizar(Endereco e) {
        String sql = "UPDATE endereco SET Rua=?, Cidade=?, Estado=?, CEP=? WHERE ID_Endereco=?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, e.getRua());
            stmt.setString(2, e.getCidade());
            stmt.setString(3, e.getEstado());
            stmt.setString(4, e.getCep());
            stmt.setInt(5, e.getIdEndereco());

            stmt.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // Deletar
    public void deletar(int id) {
        String sql = "DELETE FROM endereco WHERE ID_Endereco=?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // Buscar
    public Endereco buscarPorId(int id) {
        String sql = "SELECT * FROM endereco WHERE ID_Endereco=?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                
                // Monta o objeto Endereco
                Endereco e = new Endereco();
                e.setIdEndereco(rs.getInt("ID_Endereco"));
                e.setRua(rs.getString("Rua"));
                e.setCidade(rs.getString("Cidade"));
                e.setEstado(rs.getString("Estado"));
                e.setCep(rs.getString("CEP"));
                return e;
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return null; // não encontrado
    }

    // Listar
    public List<Endereco> listar() {
        List<Endereco> lista = new ArrayList<>();
        String sql = "SELECT * FROM endereco";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            // Adiciona cada endereço encontrado na lista
            while (rs.next()) {
                Endereco e = new Endereco();
                e.setIdEndereco(rs.getInt("ID_Endereco"));
                e.setRua(rs.getString("Rua"));
                e.setCidade(rs.getString("Cidade"));
                e.setEstado(rs.getString("Estado"));
                e.setCep(rs.getString("CEP"));
                lista.add(e);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return lista;
    }
}
