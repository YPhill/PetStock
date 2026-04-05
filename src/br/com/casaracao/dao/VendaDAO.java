package br.com.casaracao.dao;

import br.com.casaracao.connection.Conexao;
import br.com.casaracao.model.Venda;
import br.com.casaracao.model.Cliente;
import br.com.casaracao.model.Endereco;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VendaDAO {
    
    /*

    // Inserir venda
    public int inserir(Venda v) {

        String sql = """
                INSERT INTO Venda (Data_venda, Valor_total, ID_Cliente)
                VALUES (?, ?, ?)
                """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            // Data da venda
            stmt.setDate(1, new java.sql.Date(v.getDataVenda().getTime()));
            stmt.setDouble(2, v.getValorTotal());
            stmt.setInt(3, v.getCliente().getIdCliente());

            stmt.executeUpdate();

            // Retorna o ID da venda gerado automaticamente
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return -1; // erro
    }

    // listar vendas (para histórico)
    public List<Venda> listar() {

        List<Venda> lista = new ArrayList<>();

        String sql = """
            SELECT v.ID_Venda, v.Data_venda, v.Valor_total,
                   c.ID_Cliente, c.Nome,
                   e.ID_Endereco, e.Rua, e.Cidade, e.Estado, e.CEP
            FROM Venda v
            INNER JOIN Cliente c ON v.ID_Cliente = c.ID_Cliente
            INNER JOIN Endereco e ON c.ID_Endereco = e.ID_Endereco
            """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                // Endereço do cliente que realizou a venda
                Endereco end = new Endereco(
                        rs.getInt("ID_Endereco"),
                        rs.getString("Rua"),
                        rs.getString("Cidade"),
                        rs.getString("Estado"),
                        rs.getString("CEP")
                );

                // Contato Null, pois não é necessário para o histórico
                br.com.casaracao.model.Contato cont = null;

                // Monta o cliente vinculado à venda
                Cliente cli = new Cliente(
                        rs.getInt("ID_Cliente"),
                        rs.getString("Nome"),
                        end,
                        cont
                );

                // Monta o objeto Venda completo
                Venda v = new Venda(
                        rs.getInt("ID_Venda"),
                        rs.getDate("Data_venda"),
                        rs.getDouble("Valor_total"),
                        cli
                );

                lista.add(v);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return lista;
    }
    
    */
    
    
}
