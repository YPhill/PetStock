package br.com.casaracao.dao;

import br.com.casaracao.connection.Conexao;
import br.com.casaracao.model.Produto;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    public boolean salvar(Produto produto) {
        String sqlProduto = """
            INSERT INTO produto 
            (Nome, Categoria, Preco, Marca, Validade, ID_Fornecedor) 
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        String sqlEstoque = """
            INSERT INTO estoque 
            (ID_Produto, Quantidade_Atual) 
            VALUES (?, 0)
        """;

        Connection conn = null;

        try {
            conn = Conexao.getConexao();
            conn.setAutoCommit(false);

            int idProdutoGerado;

            try (PreparedStatement stmtProduto = conn.prepareStatement(sqlProduto, Statement.RETURN_GENERATED_KEYS)) {
                preencherStatementProduto(stmtProduto, produto);
                stmtProduto.executeUpdate();

                try (ResultSet rs = stmtProduto.getGeneratedKeys()) {
                    if (rs.next()) {
                        idProdutoGerado = rs.getInt(1);
                    } else {
                        conn.rollback();
                        return false;
                    }
                }
            }

            try (PreparedStatement stmtEstoque = conn.prepareStatement(sqlEstoque)) {
                stmtEstoque.setInt(1, idProdutoGerado);
                stmtEstoque.executeUpdate();
            }

            conn.commit();
            return true;

        } catch (SQLException e) {
            desfazerTransacao(conn);
            System.out.println("Erro ao salvar produto: " + e.getMessage());
            return false;

        } finally {
            fecharConexao(conn);
        }
    }

    public List<Produto> listarTodos() {
        String sql = """
            SELECT 
                p.ID_Produto,
                p.Nome,
                p.Categoria,
                p.Preco,
                p.Marca,
                p.Validade,
                p.ID_Fornecedor,
                f.Nome_Fantasia
            FROM produto p
            LEFT JOIN fornecedor f ON p.ID_Fornecedor = f.ID_Fornecedor
            ORDER BY p.Nome
        """;

        List<Produto> lista = new ArrayList<>();

        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearProduto(rs));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar produtos: " + e.getMessage());
        }

        return lista;
    }

    public List<Produto> pesquisar(String nome) {
        String sql = """
            SELECT 
                p.ID_Produto,
                p.Nome,
                p.Categoria,
                p.Preco,
                p.Marca,
                p.Validade,
                p.ID_Fornecedor,
                f.Nome_Fantasia
            FROM produto p
            LEFT JOIN fornecedor f ON p.ID_Fornecedor = f.ID_Fornecedor
            WHERE p.Nome LIKE ?
            ORDER BY p.Nome
        """;

        List<Produto> lista = new ArrayList<>();

        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + nome + "%");

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearProduto(rs));
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao pesquisar produtos: " + e.getMessage());
        }

        return lista;
    }

    public Produto buscarPorId(int id) {
        String sql = """
            SELECT 
                p.ID_Produto,
                p.Nome,
                p.Categoria,
                p.Preco,
                p.Marca,
                p.Validade,
                p.ID_Fornecedor,
                f.Nome_Fantasia
            FROM produto p
            LEFT JOIN fornecedor f ON p.ID_Fornecedor = f.ID_Fornecedor
            WHERE p.ID_Produto = ?
        """;

        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearProduto(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar produto por ID: " + e.getMessage());
        }

        return null;
    }

    public boolean atualizar(Produto produto) {
        String sql = """
            UPDATE produto 
            SET Nome = ?, Categoria = ?, Preco = ?, Marca = ?, Validade = ?, ID_Fornecedor = ?
            WHERE ID_Produto = ?
        """;

        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            preencherStatementProduto(stmt, produto);
            stmt.setInt(7, produto.getIdProduto());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar produto: " + e.getMessage());
            return false;
        }
    }

    public boolean excluir(int id) {
        String sqlEstoque = "DELETE FROM estoque WHERE ID_Produto = ?";
        String sqlProduto = "DELETE FROM produto WHERE ID_Produto = ?";

        Connection conn = null;

        try {
            conn = Conexao.getConexao();
            conn.setAutoCommit(false);

            try (PreparedStatement stmtEstoque = conn.prepareStatement(sqlEstoque)) {
                stmtEstoque.setInt(1, id);
                stmtEstoque.executeUpdate();
            }

            try (PreparedStatement stmtProduto = conn.prepareStatement(sqlProduto)) {
                stmtProduto.setInt(1, id);
                int linhasAfetadas = stmtProduto.executeUpdate();

                if (linhasAfetadas > 0) {
                    conn.commit();
                    return true;
                }

                conn.rollback();
                return false;
            }

        } catch (SQLException e) {
            desfazerTransacao(conn);
            System.out.println("Erro ao excluir produto: " + e.getMessage());
            return false;

        } finally {
            fecharConexao(conn);
        }
    }

    private void preencherStatementProduto(PreparedStatement stmt, Produto produto) throws SQLException {
        stmt.setString(1, produto.getNome());
        stmt.setString(2, produto.getCategoria());
        stmt.setDouble(3, produto.getPreco());
        stmt.setString(4, produto.getMarca());

        Date validade = produto.getValidade();
        stmt.setDate(5, validade);

        stmt.setInt(6, produto.getFornecedor().getIdFornecedor());
    }

    private Produto mapearProduto(ResultSet rs) throws SQLException {
        Produto produto = new Produto();

        produto.setIdProduto(rs.getInt("ID_Produto"));
        produto.setNome(rs.getString("Nome"));
        produto.setCategoria(rs.getString("Categoria"));
        produto.setPreco(rs.getDouble("Preco"));
        produto.setMarca(rs.getString("Marca"));
        produto.setValidade(rs.getDate("Validade"));

        produto.getFornecedor().setIdFornecedor(rs.getInt("ID_Fornecedor"));

        String nomeFornecedor = rs.getString("Nome_Fantasia");
        produto.getFornecedor().setNomeFantasia(
                nomeFornecedor != null ? nomeFornecedor : "Sem Fornecedor"
        );

        return produto;
    }

    private void desfazerTransacao(Connection conn) {
        if (conn != null) {
            try {
                conn.rollback();
            } catch (SQLException e) {
                System.out.println("Erro ao desfazer transação: " + e.getMessage());
            }
        }
    }

    private void fecharConexao(Connection conn) {
        if (conn != null) {
            try {
                conn.setAutoCommit(true);
                conn.close();
            } catch (SQLException e) {
                System.out.println("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }
}
