package br.com.casaracao.dao;

import br.com.casaracao.connection.Conexao;
import br.com.casaracao.model.Estoque;
import br.com.casaracao.model.Produto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EstoqueDAO {

    public List<Estoque> listarTodos() {
        String sql = """
            SELECT 
                p.ID_Produto,
                p.Nome,
                p.Categoria,
                p.Marca,
                e.Quantidade_Atual
            FROM produto p
            INNER JOIN estoque e ON p.ID_Produto = e.ID_Produto
            ORDER BY p.Nome
        """;

        List<Estoque> lista = new ArrayList<>();

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearEstoque(rs));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar estoque: " + e.getMessage());
        }

        return lista;
    }

    public List<Estoque> pesquisarPorNome(String nome) {
        String sql = """
            SELECT 
                p.ID_Produto,
                p.Nome,
                p.Categoria,
                p.Marca,
                e.Quantidade_Atual
            FROM produto p
            INNER JOIN estoque e ON p.ID_Produto = e.ID_Produto
            WHERE p.Nome LIKE ?
            ORDER BY p.Nome
        """;

        List<Estoque> lista = new ArrayList<>();

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + nome + "%");

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearEstoque(rs));
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao pesquisar estoque: " + e.getMessage());
        }

        return lista;
    }

    public boolean entrada(int idProduto, int quantidade) {
        String sql = """
            UPDATE estoque 
            SET Quantidade_Atual = Quantidade_Atual + ?
            WHERE ID_Produto = ?
        """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, quantidade);
            stmt.setInt(2, idProduto);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao dar entrada no estoque: " + e.getMessage());
            return false;
        }
    }

    public boolean saida(int idProduto, int quantidade) {
        String sql = """
            UPDATE estoque 
            SET Quantidade_Atual = Quantidade_Atual - ?
            WHERE ID_Produto = ?
              AND Quantidade_Atual >= ?
        """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, quantidade);
            stmt.setInt(2, idProduto);
            stmt.setInt(3, quantidade);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao dar saída no estoque: " + e.getMessage());
            return false;
        }
    }

    public boolean ajustarQuantidade(int idProduto, int novaQuantidade) {
        String sql = """
            UPDATE estoque 
            SET Quantidade_Atual = ?
            WHERE ID_Produto = ?
        """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, novaQuantidade);
            stmt.setInt(2, idProduto);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao ajustar estoque: " + e.getMessage());
            return false;
        }
    }

    public boolean criarEstoqueInicial(int idProduto) {
        String sql = """
            INSERT INTO estoque (ID_Produto, Quantidade_Atual)
            VALUES (?, 0)
        """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idProduto);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao criar estoque inicial: " + e.getMessage());
            return false;
        }
    }

    private Estoque mapearEstoque(ResultSet rs) throws SQLException {
        Produto produto = new Produto();
        produto.setIdProduto(rs.getInt("ID_Produto"));
        produto.setNome(rs.getString("Nome"));
        produto.setCategoria(rs.getString("Categoria"));
        produto.setMarca(rs.getString("Marca"));

        Estoque estoque = new Estoque();
        estoque.setProduto(produto);
        estoque.setQuantidadeAtual(rs.getInt("Quantidade_Atual"));

        return estoque;
    }
}