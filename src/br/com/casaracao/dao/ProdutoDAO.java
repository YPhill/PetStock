package br.com.casaracao.dao;

import br.com.casaracao.connection.Conexao;
import br.com.casaracao.model.Produto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    public boolean salvar(Produto p) {
        String sql = "INSERT INTO produto (Nome, Categoria, Preco, Marca, Validade, ID_Fornecedor) VALUES (?,?,?,?,?,?)";
        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getCategoria());
            stmt.setDouble(3, p.getPreco());
            stmt.setString(4, p.getMarca());
            stmt.setDate(5, p.getValidade());
            stmt.setInt(6, p.getFornecedor().getIdFornecedor());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    public List<Produto> listarTodos() {
        String sql = "SELECT p.*, f.Nome_Fantasia FROM produto p LEFT JOIN fornecedor f ON p.ID_Fornecedor = f.ID_Fornecedor";
        List<Produto> lista = new ArrayList<>();

        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearProduto(rs));
            }

            System.out.println("DEBUG: Consulta SQL executada. Produtos encontrados: " + lista.size());

        } catch (SQLException e) {
            System.out.println("ERRO CRÍTICO NO SQL: " + e.getMessage());
            e.printStackTrace();
        }
        return lista;
    }

    public List<Produto> pesquisar(String nome) {
        String sql = "SELECT p.*, f.Nome_Fantasia FROM produto p LEFT JOIN fornecedor f ON p.ID_Fornecedor = f.ID_Fornecedor WHERE p.Nome LIKE ?";
        List<Produto> lista = new ArrayList<>();
        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + nome + "%");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                lista.add(mapearProduto(rs));
            }
        } catch (SQLException e) {
            System.out.println("Erro pesquisar: " + e.getMessage());
        }
        return lista;
    }

    public Produto buscarPorId(int id) {
        String sql = "SELECT p.*, f.Nome_Fantasia FROM produto p INNER JOIN fornecedor f ON p.ID_Fornecedor = f.ID_Fornecedor WHERE p.ID_Produto = ?";
        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapearProduto(rs);
            }
        } catch (SQLException e) {
        }
        return null;
    }

    public boolean excluir(int id) {
        String sql = "DELETE FROM produto WHERE ID_Produto = ?";
        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    // Método auxiliar para evitar repetição de código
    private Produto mapearProduto(ResultSet rs) throws SQLException {
        Produto p = new Produto();
        p.setIdProduto(rs.getInt("ID_Produto"));
        p.setNome(rs.getString("Nome"));
        p.setCategoria(rs.getString("Categoria"));
        p.setPreco(rs.getDouble("Preco"));
        p.setMarca(rs.getString("Marca"));
        p.setValidade(rs.getDate("Validade"));

        p.getFornecedor().setIdFornecedor(rs.getInt("ID_Fornecedor"));
        // AQUI ESTÁ A CORREÇÃO:
        String nomeF = rs.getString("Nome_Fantasia");
        p.getFornecedor().setNomeFantasia(nomeF != null ? nomeF : "Sem Fornecedor");

        return p;
    }

    public boolean atualizar(Produto p) {
        String sql = "UPDATE produto SET Nome=?, Categoria=?, Preco=?, Marca=?, Validade=?, ID_Fornecedor=? WHERE ID_Produto=?";
        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getCategoria());
            stmt.setDouble(3, p.getPreco());
            stmt.setString(4, p.getMarca());
            stmt.setDate(5, p.getValidade());
            stmt.setInt(6, p.getFornecedor().getIdFornecedor());
            stmt.setInt(7, p.getIdProduto());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar: " + e.getMessage());
            return false;
        }
    }
}
