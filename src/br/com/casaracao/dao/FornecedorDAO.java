package br.com.casaracao.dao;

import br.com.casaracao.connection.Conexao;
import br.com.casaracao.model.Fornecedor;
import br.com.casaracao.model.Endereco;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FornecedorDAO {

    // EnderecoDAO para manipular o endereço do fornecedor
    private EnderecoDAO enderecoDAO = new EnderecoDAO();

    // Inserir
    public int inserir(Fornecedor f) {

        try (Connection conn = Conexao.getConexao()) {

            // Primeiro insere o endereço e pega o ID gerado
            int idEndereco = enderecoDAO.inserir(f.getEndereco());

            String sql = """
                    INSERT INTO Fornecedor
                    (Nome_Fantasia, CNPJ, Contrato_Social, ID_Endereco, ID_Cliente)
                    VALUES (?, ?, ?, ?, NULL);
                    """;

            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            stmt.setString(1, f.getNomeFantasia());
            stmt.setString(2, f.getCnpj());
            stmt.setString(3, f.getContratoSocial());
            stmt.setInt(4, idEndereco);

            stmt.executeUpdate();

            // Recupera o IDFornecedor gerado na inserção
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return -1; // erro
    }

    // atualizar
    public void atualizar(Fornecedor f) {

        // Atualiza primeiro o endereço vinculado ao fornecedor
        enderecoDAO.atualizar(f.getEndereco());

        String sql = """
                UPDATE Fornecedor
                SET Nome_Fantasia=?, CNPJ=?, Contrato_Social=?
                WHERE ID_Fornecedor=?
                """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, f.getNomeFantasia());
            stmt.setString(2, f.getCnpj());
            stmt.setString(3, f.getContratoSocial());
            stmt.setInt(4, f.getIdFornecedor());

            stmt.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // deletar
    public void deletar(Fornecedor f) {

        // Remove o fornecedor pelo ID
        String sql = "DELETE FROM Fornecedor WHERE ID_Fornecedor=?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, f.getIdFornecedor());
            stmt.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        // Removendo o endereço que estava ligado a ele
        enderecoDAO.deletar(f.getEndereco().getIdEndereco());
    }

    // Listar
    public List<Fornecedor> listar() {

        List<Fornecedor> lista = new ArrayList<>();

        String sql = """
                SELECT f.ID_Fornecedor, f.Nome_Fantasia, f.CNPJ, f.Contrato_Social,
                       e.ID_Endereco, e.Rua, e.Cidade, e.Estado, e.CEP
                FROM Fornecedor f
                INNER JOIN endereco e ON f.ID_Endereco = e.ID_Endereco
                """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                // Monta o endereço do fornecedor
                Endereco e = new Endereco(
                        rs.getInt("ID_Endereco"),
                        rs.getString("Rua"),
                        rs.getString("Cidade"),
                        rs.getString("Estado"),
                        rs.getString("CEP")
                );

                // Monta o fornecedor completo com endereço
                Fornecedor f = new Fornecedor(
                        rs.getInt("ID_Fornecedor"),
                        rs.getString("Nome_Fantasia"),
                        rs.getString("CNPJ"),
                        rs.getString("Contrato_Social"),
                        e
                );

                lista.add(f);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return lista;
    }

    // Buscar
    public Fornecedor buscarPorId(int id) {

        String sql = """
                SELECT f.ID_Fornecedor, f.Nome_Fantasia, f.CNPJ, f.Contrato_Social,
                       e.ID_Endereco, e.Rua, e.Cidade, e.Estado, e.CEP
                FROM Fornecedor f
                INNER JOIN endereco e ON f.ID_Endereco = e.ID_Endereco
                WHERE ID_Fornecedor = ?
                """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                Endereco e = new Endereco(
                        rs.getInt("ID_Endereco"),
                        rs.getString("Rua"),
                        rs.getString("Cidade"),
                        rs.getString("Estado"),
                        rs.getString("CEP")
                );

                // Retorna o fornecedor já com seu endereço completo
                return new Fornecedor(
                        rs.getInt("ID_Fornecedor"),
                        rs.getString("Nome_Fantasia"),
                        rs.getString("CNPJ"),
                        rs.getString("Contrato_Social"),
                        e
                );
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return null; // não encontrado
    }

}
