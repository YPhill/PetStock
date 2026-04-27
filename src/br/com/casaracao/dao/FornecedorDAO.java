package br.com.casaracao.dao;

import br.com.casaracao.connection.Conexao;
import br.com.casaracao.model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FornecedorDAO {

    public List<Fornecedor> listarTodos() {
        List<Fornecedor> lista = new ArrayList<>();
        String sql = "SELECT f.*, e.*, cf.* FROM fornecedor f "
                + "INNER JOIN endereco e ON f.ID_Endereco = e.ID_Endereco "
                + "LEFT JOIN contato_fornecedor cf ON f.ID_Fornecedor = cf.ID_Fornecedor";

        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Fornecedor f = new Fornecedor();
                f.setIdFornecedor(rs.getInt("ID_Fornecedor"));
                f.setNomeFantasia(rs.getString("Nome_Fantasia"));
                f.setCnpj(rs.getString("CNPJ"));
                f.setContratoSocial(rs.getString("Contrato_Social"));

                f.getEndereco().setRua(rs.getString("Rua"));
                f.getEndereco().setCidade(rs.getString("Cidade"));
                f.getEndereco().setEstado(rs.getString("Estado"));
                f.getEndereco().setCep(rs.getString("CEP"));

                f.getContato().setTelefone(rs.getString("Telefone"));
                f.getContato().setCelular(rs.getString("Celular"));
                f.getContato().setEmail(rs.getString("Email"));

                lista.add(f);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar fornecedores: " + e.getMessage());
        }
        return lista;
    }
    
  
    // Lógica de salvar (Seguindo a mesma estrutura do Cliente)
    public boolean salvar(Fornecedor f) {
        Connection conn = null;
        try {
            conn = Conexao.getConexao();
            conn.setAutoCommit(false);

            // 1. Salvar Endereço... (Use o mesmo código do ClienteDAO adaptado)
            // 2. Salvar Fornecedor...
            // 3. Salvar Contato...
            conn.commit();
            return true;
        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException ex) {
            }
            return false;
        }
    }

    public boolean salvarCompleto(br.com.casaracao.model.Fornecedor f) {
        java.sql.Connection conn = null;
        try {
            conn = br.com.casaracao.connection.Conexao.getConexao();
            conn.setAutoCommit(false); // Garante a integridade: salva tudo ou nada

            // 1. Inserir Endereço
            String sqlEnd = "INSERT INTO endereco (Rua, Cidade, Estado, CEP) VALUES (?,?,?,?)";
            java.sql.PreparedStatement psEnd = conn.prepareStatement(sqlEnd, java.sql.Statement.RETURN_GENERATED_KEYS);
            psEnd.setString(1, f.getEndereco().getRua());
            psEnd.setString(2, f.getEndereco().getCidade());
            psEnd.setString(3, f.getEndereco().getEstado());
            psEnd.setString(4, f.getEndereco().getCep());
            psEnd.executeUpdate();
            java.sql.ResultSet rsEnd = psEnd.getGeneratedKeys();
            int idEnd = rsEnd.next() ? rsEnd.getInt(1) : 0;

            // 2. Inserir Fornecedor
            String sqlFor = "INSERT INTO fornecedor (Nome_Fantasia, CNPJ, Contrato_Social, ID_Endereco) VALUES (?,?,?,?)";
            java.sql.PreparedStatement psFor = conn.prepareStatement(sqlFor, java.sql.Statement.RETURN_GENERATED_KEYS);
            psFor.setString(1, f.getNomeFantasia());
            psFor.setString(2, f.getCnpj());
            psFor.setString(3, f.getContratoSocial());
            psFor.setInt(4, idEnd);
            psFor.executeUpdate();
            java.sql.ResultSet rsFor = psFor.getGeneratedKeys();
            int idFor = rsFor.next() ? rsFor.getInt(1) : 0;

            // 3. Inserir Contato
            String sqlCont = "INSERT INTO contato_fornecedor (Telefone, Celular, Email, ID_Fornecedor) VALUES (?,?,?,?)";
            java.sql.PreparedStatement psCont = conn.prepareStatement(sqlCont);
            psCont.setString(1, f.getContato().getTelefone());
            psCont.setString(2, f.getContato().getCelular());
            psCont.setString(3, f.getContato().getEmail());
            psCont.setInt(4, idFor);
            psCont.executeUpdate();

            conn.commit();
            return true;
        } catch (java.sql.SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (java.sql.SQLException ex) {
            }
            System.out.println("Erro ao salvar fornecedor: " + e.getMessage());
            return false;
        }
    }

    public br.com.casaracao.model.Fornecedor buscarPorId(int id) {
        String sql = "SELECT f.*, e.*, cf.* FROM fornecedor f "
                + "INNER JOIN endereco e ON f.ID_Endereco = e.ID_Endereco "
                + "LEFT JOIN contato_fornecedor cf ON f.ID_Fornecedor = cf.ID_Fornecedor "
                + "WHERE f.ID_Fornecedor = ?";

        try (java.sql.Connection conn = br.com.casaracao.connection.Conexao.getConexao(); java.sql.PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            java.sql.ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                br.com.casaracao.model.Fornecedor f = new br.com.casaracao.model.Fornecedor();
                f.setIdFornecedor(rs.getInt("ID_Fornecedor"));
                f.setNomeFantasia(rs.getString("Nome_Fantasia"));
                f.setCnpj(rs.getString("CNPJ"));
                f.setContratoSocial(rs.getString("Contrato_Social"));

                f.getEndereco().setRua(rs.getString("Rua"));
                f.getEndereco().setCidade(rs.getString("Cidade"));
                f.getEndereco().setEstado(rs.getString("Estado"));
                f.getEndereco().setCep(rs.getString("CEP"));

                f.getContato().setTelefone(rs.getString("Telefone"));
                f.getContato().setCelular(rs.getString("Celular"));
                f.getContato().setEmail(rs.getString("Email"));
                return f;
            }
        } catch (java.sql.SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        return null;
    }

    public List<Fornecedor> buscarPorNome(String nome) {
        List<Fornecedor> lista = new ArrayList<>();
        // O LIKE '%?%' busca qualquer fornecedor que contenha o texto digitado
        String sql = "SELECT f.*, e.*, cf.* FROM fornecedor f "
                + "INNER JOIN endereco e ON f.ID_Endereco = e.ID_Endereco "
                + "LEFT JOIN contato_fornecedor cf ON f.ID_Fornecedor = cf.ID_Fornecedor "
                + "WHERE f.Nome_Fantasia LIKE ?";

        try (java.sql.Connection conn = br.com.casaracao.connection.Conexao.getConexao(); java.sql.PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + nome + "%");
            java.sql.ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Fornecedor f = new Fornecedor();
                f.setIdFornecedor(rs.getInt("ID_Fornecedor"));
                f.setNomeFantasia(rs.getString("Nome_Fantasia"));
                f.setCnpj(rs.getString("CNPJ"));
                f.setContratoSocial(rs.getString("Contrato_Social"));

                f.getEndereco().setRua(rs.getString("Rua"));
                f.getEndereco().setCidade(rs.getString("Cidade"));
                f.getEndereco().setEstado(rs.getString("Estado"));
                f.getEndereco().setCep(rs.getString("CEP"));

                f.getContato().setTelefone(rs.getString("Telefone"));
                f.getContato().setCelular(rs.getString("Celular"));
                f.getContato().setEmail(rs.getString("Email"));

                lista.add(f);
            }
        } catch (java.sql.SQLException e) {
            System.out.println("Erro na busca: " + e.getMessage());
        }
        return lista;
    }

    public boolean excluirCompleto(int id) {
        String sqlCont = "DELETE FROM contato_fornecedor WHERE ID_Fornecedor = ?";
        String sqlFor = "DELETE FROM fornecedor WHERE ID_Fornecedor = ?";

        java.sql.Connection conn = null;
        try {
            conn = br.com.casaracao.connection.Conexao.getConexao();
            conn.setAutoCommit(false); // Inicia transação de segurança

            // 1. Exclui o contato (filho) primeiro
            java.sql.PreparedStatement psCont = conn.prepareStatement(sqlCont);
            psCont.setInt(1, id);
            psCont.executeUpdate();

            // 2. Exclui o fornecedor (pai)
            java.sql.PreparedStatement psFor = conn.prepareStatement(sqlFor);
            psFor.setInt(1, id);
            psFor.executeUpdate();

            conn.commit(); // Confirma as exclusões
            return true;
        } catch (java.sql.SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (java.sql.SQLException ex) {
            }
            System.out.println("Erro ao excluir fornecedor: " + e.getMessage());
            return false;
        }
    }

    public boolean editarCompleto(br.com.casaracao.model.Fornecedor f) {
        String sql = "UPDATE fornecedor SET Nome_Fantasia = ?, CNPJ = ?, Contrato_Social = ? WHERE ID_Fornecedor = ?";
        try (java.sql.Connection conn = br.com.casaracao.connection.Conexao.getConexao(); java.sql.PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, f.getNomeFantasia());
            stmt.setString(2, f.getCnpj());
            stmt.setString(3, f.getContratoSocial());
            stmt.setInt(4, f.getIdFornecedor()); // Garante que altera o correto
            stmt.executeUpdate();
            return true;
        } catch (java.sql.SQLException e) {
            System.out.println("Erro ao editar: " + e.getMessage());
            return false;
        }
    }
}
