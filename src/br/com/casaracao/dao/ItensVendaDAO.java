package br.com.casaracao.dao;

import br.com.casaracao.connection.Conexao;
import br.com.casaracao.model.ItensVenda;

import java.sql.*;

public class ItensVendaDAO {

    // Usado para atualizar o estoque após registrar o item da venda
    private EstoqueDAO estoqueDAO = new EstoqueDAO();
    private ProdutoDAO produtoDAO = new ProdutoDAO();

    // Inserir item da venda no banco
    public void inserirItem(ItensVenda item) {

        String sql = """
                INSERT INTO Itens_venda (ID_Venda, ID_Produto, Quantidade, Preco_Unitario)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Preenche os dados do item
            stmt.setInt(1, item.getVenda().getIdVenda());
            stmt.setInt(2, item.getProduto().getIdProduto());
            stmt.setInt(3, item.getQuantidade());
            stmt.setDouble(4, item.getPrecoUnitario());

            stmt.executeUpdate();

            // Após registrar o item, reduz o estoque daquele produto
            estoqueDAO.removerQuantidade(item.getProduto().getIdProduto(), item.getQuantidade());

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
