package br.com.casaracao.dao;

import br.com.casaracao.connection.Conexao;
import br.com.casaracao.model.Produto;
import br.com.casaracao.model.Fornecedor;
import br.com.casaracao.model.Endereco;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    // Usado para buscar fornecedores em outros pontos
    private FornecedorDAO fornecedorDAO = new FornecedorDAO();

    // Inserir
    public int inserir(Produto p) {

        String sql = """
                INSERT INTO Produto 
                (Nome, Categoria, Preco, Marca, Validade, ID_Fornecedor)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            // Preenche os campos do produto
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getCategoria());
            stmt.setDouble(3, p.getPreco());
            stmt.setString(4, p.getMarca());

            // Converte a data para Date
            java.sql.Date validadeSQL = new java.sql.Date(p.getValidade().getTime());
            stmt.setDate(5, validadeSQL);

            // Relacionando o produto ao fornecedor
            stmt.setInt(6, p.getFornecedor().getIdFornecedor());

            stmt.executeUpdate();

            // Recupera o ID_Produto gerado automaticamente
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return -1; // erro ao inserir
    }

    // atualizar
    public void atualizar(Produto p) {

        String sql = """
                UPDATE Produto 
                SET Nome=?, Categoria=?, Preco=?, Marca=?, Validade=?, ID_Fornecedor=?
                WHERE ID_Produto=?
                """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getCategoria());
            stmt.setDouble(3, p.getPreco());
            stmt.setString(4, p.getMarca());
            stmt.setDate(5, new java.sql.Date(p.getValidade().getTime()));
            stmt.setInt(6, p.getFornecedor().getIdFornecedor());
            stmt.setInt(7, p.getIdProduto());

            stmt.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // deletar
    public void deletar(int id) {

        String sql = "DELETE FROM Produto WHERE ID_Produto=?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // listar
    public List<Produto> listar() {

        List<Produto> lista = new ArrayList<>();

        String sql = """
                SELECT p.ID_Produto, p.Nome, p.Categoria, p.Preco, p.Marca, p.Validade,
                       f.ID_Fornecedor, f.Nome_Fantasia, f.CNPJ, f.Contrato_Social,
                       e.ID_Endereco, e.Rua, e.Cidade, e.Estado, e.CEP
                FROM Produto p
                INNER JOIN Fornecedor f ON p.ID_Fornecedor = f.ID_Fornecedor
                INNER JOIN Endereco e ON f.ID_Endereco = e.ID_Endereco
                """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                // Endereço do fornecedor
                Endereco end = new Endereco(
                        rs.getInt("ID_Endereco"),
                        rs.getString("Rua"),
                        rs.getString("Cidade"),
                        rs.getString("Estado"),
                        rs.getString("CEP")
                );

                // Fornecedor do produto
                Fornecedor f = new Fornecedor(
                        rs.getInt("ID_Fornecedor"),
                        rs.getString("Nome_Fantasia"),
                        rs.getString("CNPJ"),
                        rs.getString("Contrato_Social"),
                        end
                );

                // Produto com fornecedor e endereço
                Produto p = new Produto(
                        rs.getInt("ID_Produto"),
                        rs.getString("Nome"),
                        rs.getString("Categoria"),
                        rs.getDouble("Preco"),
                        rs.getString("Marca"),
                        rs.getDate("Validade"),
                        f
                );

                lista.add(p);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return lista;
    }

    // Buscar
    public Produto buscarPorId(int id) {

        String sql = """
                SELECT p.ID_Produto, p.Nome, p.Categoria, p.Preco, p.Marca, p.Validade,
                       f.ID_Fornecedor, f.Nome_Fantasia, f.CNPJ, f.Contrato_Social,
                       e.ID_Endereco, e.Rua, e.Cidade, e.Estado, e.CEP
                FROM Produto p
                INNER JOIN Fornecedor f ON p.ID_Fornecedor = f.ID_Fornecedor
                INNER JOIN Endereco e ON f.ID_Endereco = e.ID_Endereco
                WHERE p.ID_Produto = ?
                """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                Endereco end = new Endereco(
                        rs.getInt("ID_Endereco"),
                        rs.getString("Rua"),
                        rs.getString("Cidade"),
                        rs.getString("Estado"),
                        rs.getString("CEP")
                );

                Fornecedor f = new Fornecedor(
                        rs.getInt("ID_Fornecedor"),
                        rs.getString("Nome_Fantasia"),
                        rs.getString("CNPJ"),
                        rs.getString("Contrato_Social"),
                        end
                );

                // Retorna o produto encontrado com fornecedor e endereço
                return new Produto(
                        rs.getInt("ID_Produto"),
                        rs.getString("Nome"),
                        rs.getString("Categoria"),
                        rs.getDouble("Preco"),
                        rs.getString("Marca"),
                        rs.getDate("Validade"),
                        f
                );
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return null; // não encontrado
    }

}
