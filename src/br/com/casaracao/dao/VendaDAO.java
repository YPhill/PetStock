package br.com.casaracao.dao;

import br.com.casaracao.connection.Conexao;
import br.com.casaracao.model.ItensVenda;
import br.com.casaracao.model.Venda;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class VendaDAO {

    public boolean salvar(Venda venda) {
        String sqlVenda = """
            INSERT INTO venda 
            (Data_venda, Valor_total, ID_Cliente)
            VALUES (?, ?, ?)
        """;

        String sqlItem = """
            INSERT INTO itens_venda
            (ID_Venda, ID_Produto, Quantidade, Preco_unitario)
            VALUES (?, ?, ?, ?)
        """;

        String sqlBaixarEstoque = """
            UPDATE estoque
            SET Quantidade_Atual = Quantidade_Atual - ?
            WHERE ID_Produto = ?
              AND Quantidade_Atual >= ?
        """;

        Connection conn = null;

        try {
            conn = Conexao.getConexao();
            conn.setAutoCommit(false);

            int idVendaGerado = inserirVenda(conn, sqlVenda, venda);

            if (idVendaGerado <= 0) {
                conn.rollback();
                return false;
            }

            for (ItensVenda item : venda.getItens()) {
                boolean estoqueBaixado = baixarEstoque(conn, sqlBaixarEstoque, item);

                if (!estoqueBaixado) {
                    conn.rollback();
                    return false;
                }

                inserirItemVenda(conn, sqlItem, idVendaGerado, item);
            }

            conn.commit();
            return true;

        } catch (SQLException e) {
            desfazerTransacao(conn);
            System.out.println("Erro ao salvar venda: " + e.getMessage());
            return false;

        } finally {
            fecharConexao(conn);
        }
    }

    private int inserirVenda(Connection conn, String sql, Venda venda) throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            if (venda.getDataVenda() == null) {
                stmt.setDate(1, new Date(System.currentTimeMillis()));
            } else {
                stmt.setDate(1, venda.getDataVenda());
            }

            stmt.setDouble(2, venda.getValorTotal());

            if (venda.isVendaSemCliente()) {
                stmt.setNull(3, java.sql.Types.INTEGER);
            } else {
                stmt.setInt(3, venda.getCliente().getIdCliente());
            }

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

            return -1;
        }
    }

    private void inserirItemVenda(Connection conn, String sql, int idVenda, ItensVenda item) throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idVenda);
            stmt.setInt(2, item.getProduto().getIdProduto());
            stmt.setInt(3, item.getQuantidade());
            stmt.setDouble(4, item.getPrecoUnitario());

            stmt.executeUpdate();
        }
    }

    private boolean baixarEstoque(Connection conn, String sql, ItensVenda item) throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, item.getQuantidade());
            stmt.setInt(2, item.getProduto().getIdProduto());
            stmt.setInt(3, item.getQuantidade());

            return stmt.executeUpdate() > 0;
        }
    }

    private void desfazerTransacao(Connection conn) {
        if (conn != null) {
            try {
                conn.rollback();
            } catch (SQLException e) {
                System.out.println("Erro ao desfazer venda: " + e.getMessage());
            }
        }
    }

    private void fecharConexao(Connection conn) {
        if (conn != null) {
            try {
                conn.setAutoCommit(true);
                conn.close();
            } catch (SQLException e) {
                System.out.println("Erro ao fechar conexão da venda: " + e.getMessage());
            }
        }
    }
}
