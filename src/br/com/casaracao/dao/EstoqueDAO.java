package br.com.casaracao.dao;

import br.com.casaracao.connection.Conexao;
import br.com.casaracao.model.Estoque;
import br.com.casaracao.model.Produto;
import br.com.casaracao.model.Fornecedor;
import br.com.casaracao.model.Endereco;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstoqueDAO {

    // Buscar o produto quando necessário
    private ProdutoDAO produtoDAO = new ProdutoDAO();

    // Inserir um novo registro de estoque
    public int inserir(Estoque e) {

        String sql = """
                INSERT INTO Estoque (Quantidade_Atual, ID_Produto)
                VALUES (?, ?)
                """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            // Quantidade atual e ID do produto vinculado ao estoque
            stmt.setInt(1, e.getQuantidadeAtual());
            stmt.setInt(2, e.getProduto().getIdProduto());

            stmt.executeUpdate();

            // Recupera o ID_Estoque gerado
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return -1; // erro
    }

    // Atualizar um registro de estoque existente
    public void atualizar(Estoque e) {

        String sql = """
                UPDATE Estoque 
                SET Quantidade_Atual=?, ID_Produto=?
                WHERE ID_Estoque=?
                """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, e.getQuantidadeAtual());
            stmt.setInt(2, e.getProduto().getIdProduto());
            stmt.setInt(3, e.getIdEstoque());

            stmt.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // Deletar um registro de estoque pelo ID
    public void deletar(int id) {

        String sql = "DELETE FROM Estoque WHERE ID_Estoque=?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // Listar todos os registros de estoque com produto, fornecedor e endereço
    public List<Estoque> listar() {

        List<Estoque> lista = new ArrayList<>();

        String sql = """
        SELECT e.ID_Estoque, e.Quantidade_Atual,
               p.ID_Produto, p.Nome, p.Categoria, p.Preco, p.Marca, p.Validade,
               f.ID_Fornecedor, f.Nome_Fantasia, f.CNPJ, f.Contrato_Social,
               en.ID_Endereco, en.Rua, en.Cidade, en.Estado, en.CEP
        FROM Estoque e
        INNER JOIN Produto p ON e.ID_Produto = p.ID_Produto
        INNER JOIN Fornecedor f ON p.ID_Fornecedor = f.ID_Fornecedor
        INNER JOIN Endereco en ON f.ID_Endereco = en.ID_Endereco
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

                // Produto relacionado ao estoque
                Produto p = new Produto(
                        rs.getInt("ID_Produto"),
                        rs.getString("Nome"),
                        rs.getString("Categoria"),
                        rs.getDouble("Preco"),
                        rs.getString("Marca"),
                        rs.getDate("Validade"),
                        f
                );

                // Objeto Estoque 
                Estoque e = new Estoque(
                        rs.getInt("ID_Estoque"),
                        rs.getInt("Quantidade_Atual"),
                        p
                );

                lista.add(e);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return lista;
    }

    // Buscar estoque pelo ID do estoque
    public Estoque buscarPorId(int id) {

        String sql = """
                SELECT e.ID_Estoque, e.Quantidade_Atual,
                       p.ID_Produto, p.Nome, p.Categoria, p.Preco, p.Marca, p.Validade,
                       f.ID_Fornecedor, f.Nome_Fantasia, f.CNPJ, f.Contrato_Social,
                       en.ID_Endereco, en.Rua, en.Cidade, en.Estado, en.CEP
                FROM Estoque e
                INNER JOIN Produto p ON e.ID_Produto = p.ID_Produto
                INNER JOIN Fornecedor f ON p.ID_Fornecedor = f.ID_Fornecedor
                INNER JOIN Endereco en ON f.ID_Endereco = en.ID_Endereco
                WHERE e.ID_Estoque = ?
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

                Produto p = new Produto(
                        rs.getInt("ID_Produto"),
                        rs.getString("Nome"),
                        rs.getString("Categoria"),
                        rs.getDouble("Preco"),
                        rs.getString("Marca"),
                        rs.getDate("Validade"),
                        f
                );

                return new Estoque(
                        rs.getInt("ID_Estoque"),
                        rs.getInt("Quantidade_Atual"),
                        p
                );
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return null;
    }

    // Adicionar quantidade ao estoque de um produto
    public void adicionarQuantidade(int idProduto, int qtd) {

        // Verificando se já existe estoque para o produto
        Estoque existente = buscarPorProduto(idProduto);

        if (existente != null) {
            // Se já existe, apenas soma a quantidade
            String sql = """
                    UPDATE Estoque
                    SET Quantidade_Atual = Quantidade_Atual + ?
                    WHERE ID_Produto = ?
                    """;

            try (Connection conn = Conexao.getConexao();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setInt(1, qtd);
                stmt.setInt(2, idProduto);
                stmt.executeUpdate();

            } catch (SQLException ex) {
                ex.printStackTrace();
            }

        } else {
            // Se não existe, cria um novo registro de estoque
            String sql = """
                    INSERT INTO Estoque (Quantidade_Atual, ID_Produto)
                    VALUES (?, ?)
                    """;

            try (Connection conn = Conexao.getConexao();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setInt(1, qtd);
                stmt.setInt(2, idProduto);
                stmt.executeUpdate();

            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    // Remover quantidade do estoque de um produto
    public void removerQuantidade(int idProduto, int qtd) {

        String sql = """
                UPDATE Estoque 
                SET Quantidade_Atual = Quantidade_Atual - ?
                WHERE ID_Produto = ?
                """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, qtd);
            stmt.setInt(2, idProduto);

            stmt.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // Buscar estoque pelo ID do produto
    public Estoque buscarPorProduto(int idProduto) {

        String sql = """
                SELECT * FROM Estoque
                WHERE ID_Produto = ?
                """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idProduto);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                
                // Busca o produto completo pelo DAO
                Produto p = produtoDAO.buscarPorId(idProduto);

                return new Estoque(
                        rs.getInt("ID_Estoque"),
                        rs.getInt("Quantidade_Atual"),
                        p
                );
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return null;
    }

}
