package br.com.casaracao.dao;

import br.com.casaracao.connection.Conexao;
import br.com.casaracao.model.RelatorioItemVenda;
import br.com.casaracao.model.RelatorioVenda;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class RelatorioVendaDAO {

    public List<RelatorioVenda> listarTodas() {
        String sql = """
            SELECT 
                v.ID_Venda,
                v.Data_venda,
                v.Valor_total,
                COALESCE(c.Nome, 'Sem cliente') AS Nome_Cliente
            FROM venda v
            LEFT JOIN cliente c ON v.ID_Cliente = c.ID_Cliente
            ORDER BY v.Data_venda DESC, v.ID_Venda DESC
        """;

        List<RelatorioVenda> lista = new ArrayList<>();

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearVenda(rs));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar vendas: " + e.getMessage());
        }

        return lista;
    }

    public List<RelatorioVenda> filtrarPorPeriodo(Date dataInicial, Date dataFinal) {
        String sql = """
            SELECT 
                v.ID_Venda,
                v.Data_venda,
                v.Valor_total,
                COALESCE(c.Nome, 'Sem cliente') AS Nome_Cliente
            FROM venda v
            LEFT JOIN cliente c ON v.ID_Cliente = c.ID_Cliente
            WHERE v.Data_venda BETWEEN ? AND ?
            ORDER BY v.Data_venda DESC, v.ID_Venda DESC
        """;

        List<RelatorioVenda> lista = new ArrayList<>();

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDate(1, dataInicial);
            stmt.setDate(2, dataFinal);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearVenda(rs));
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao filtrar vendas por período: " + e.getMessage());
        }

        return lista;
    }

    public List<RelatorioItemVenda> buscarItensDaVenda(int idVenda) {
        String sql = """
            SELECT 
                p.Nome AS Nome_Produto,
                iv.Quantidade,
                iv.Preco_unitario
            FROM itens_venda iv
            INNER JOIN produto p ON iv.ID_Produto = p.ID_Produto
            WHERE iv.ID_Venda = ?
            ORDER BY p.Nome
        """;

        List<RelatorioItemVenda> lista = new ArrayList<>();

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idVenda);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    RelatorioItemVenda item = new RelatorioItemVenda();

                    item.setNomeProduto(rs.getString("Nome_Produto"));
                    item.setQuantidade(rs.getInt("Quantidade"));
                    item.setPrecoUnitario(rs.getDouble("Preco_unitario"));

                    lista.add(item);
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar itens da venda: " + e.getMessage());
        }

        return lista;
    }

    public boolean excluirVenda(int idVenda) {
        String sqlItens = "DELETE FROM itens_venda WHERE ID_Venda = ?";
        String sqlVenda = "DELETE FROM venda WHERE ID_Venda = ?";

        Connection conn = null;

        try {
            conn = Conexao.getConexao();
            conn.setAutoCommit(false);

            try (PreparedStatement stmtItens = conn.prepareStatement(sqlItens)) {
                stmtItens.setInt(1, idVenda);
                stmtItens.executeUpdate();
            }

            try (PreparedStatement stmtVenda = conn.prepareStatement(sqlVenda)) {
                stmtVenda.setInt(1, idVenda);

                int linhasAfetadas = stmtVenda.executeUpdate();

                if (linhasAfetadas > 0) {
                    conn.commit();
                    return true;
                }

                conn.rollback();
                return false;
            }

        } catch (SQLException e) {
            desfazerTransacao(conn);
            System.out.println("Erro ao excluir venda: " + e.getMessage());
            return false;

        } finally {
            fecharConexao(conn);
        }
    }

    private RelatorioVenda mapearVenda(ResultSet rs) throws SQLException {
        RelatorioVenda venda = new RelatorioVenda();

        venda.setIdVenda(rs.getInt("ID_Venda"));
        venda.setDataVenda(rs.getDate("Data_venda"));
        venda.setValorTotal(rs.getDouble("Valor_total"));
        venda.setNomeCliente(rs.getString("Nome_Cliente"));

        return venda;
    }

    private void desfazerTransacao(Connection conn) {
        if (conn != null) {
            try {
                conn.rollback();
            } catch (SQLException e) {
                System.out.println("Erro ao desfazer exclusão de venda: " + e.getMessage());
            }
        }
    }

    private void fecharConexao(Connection conn) {
        if (conn != null) {
            try {
                conn.setAutoCommit(true);
                conn.close();
            } catch (SQLException e) {
                System.out.println("Erro ao fechar conexão do relatório: " + e.getMessage());
            }
        }
    }
}