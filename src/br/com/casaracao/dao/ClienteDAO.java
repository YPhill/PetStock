package br.com.casaracao.dao;

import br.com.casaracao.connection.Conexao;
import br.com.casaracao.model.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    public boolean salvarCompleto(Cliente cli) {
        Connection conn = null;
        try {
            conn = Conexao.getConexao();
            conn.setAutoCommit(false);

            String sqlEnd = "INSERT INTO endereco (Rua, Cidade, Estado, CEP) VALUES (?,?,?,?)";
            PreparedStatement psEnd = conn.prepareStatement(sqlEnd, Statement.RETURN_GENERATED_KEYS);
            psEnd.setString(1, cli.getEndereco().getRua());
            psEnd.setString(2, cli.getEndereco().getCidade());
            psEnd.setString(3, cli.getEndereco().getEstado());
            psEnd.setString(4, cli.getEndereco().getCep());
            psEnd.executeUpdate();

            ResultSet rsEnd = psEnd.getGeneratedKeys();
            int idEnd = rsEnd.next() ? rsEnd.getInt(1) : 0;

            String sqlCli = "INSERT INTO cliente (Nome, ID_Endereco) VALUES (?,?)";
            PreparedStatement psCli = conn.prepareStatement(sqlCli, Statement.RETURN_GENERATED_KEYS);
            psCli.setString(1, cli.getNome());
            psCli.setInt(2, idEnd);
            psCli.executeUpdate();

            ResultSet rsCli = psCli.getGeneratedKeys();
            int idCli = rsCli.next() ? rsCli.getInt(1) : 0;

            String sqlCont = "INSERT INTO contato_cliente (Telefone, Celular, Email, ID_Cliente) VALUES (?,?,?,?)";
            PreparedStatement psCont = conn.prepareStatement(sqlCont);
            psCont.setString(1, cli.getContato().getTelefone());
            psCont.setString(2, cli.getContato().getCelular());
            psCont.setString(3, cli.getContato().getEmail());
            psCont.setInt(4, idCli);
            psCont.executeUpdate();

            conn.commit();
            return true;
        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException ex) {
            }
            System.out.println("Erro ao salvar: " + e.getMessage());
            return false;
        }
    }

    public List<Cliente> listarTodos() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT c.ID_Cliente, c.Nome, e.ID_Endereco, e.Rua, e.Cidade, e.Estado, e.CEP, ct.ID_Contato, ct.Telefone, ct.Celular, ct.Email "
                + "FROM cliente c "
                + "INNER JOIN endereco e ON c.ID_Endereco = e.ID_Endereco "
                + "LEFT JOIN contato_cliente ct ON c.ID_Cliente = ct.ID_Cliente";

        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearCliente(rs));
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao listar: " + ex.getMessage());
        }
        return lista;
    }

    public boolean excluirCompleto(br.com.casaracao.model.Cliente cli) {
        String sqlCont = "DELETE FROM contato_cliente WHERE ID_Cliente = ?";
        String sqlCli = "DELETE FROM cliente WHERE ID_Cliente = ?";
        String sqlEnd = "DELETE FROM endereco WHERE ID_Endereco = ?";

        java.sql.Connection conn = null;
        try {
            conn = br.com.casaracao.connection.Conexao.getConexao();
            conn.setAutoCommit(false); // Transação iniciada

            // Exclui na ordem correta: Contato -> Cliente -> Endereço
            java.sql.PreparedStatement ps1 = conn.prepareStatement(sqlCont);
            ps1.setInt(1, cli.getIdCliente());
            ps1.executeUpdate();

            java.sql.PreparedStatement ps2 = conn.prepareStatement(sqlCli);
            ps2.setInt(1, cli.getIdCliente());
            ps2.executeUpdate();

            java.sql.PreparedStatement ps3 = conn.prepareStatement(sqlEnd);
            ps3.setInt(1, cli.getEndereco().getIdEndereco());
            ps3.executeUpdate();

            conn.commit(); // Salva as alterações
            return true;
        } catch (java.sql.SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (java.sql.SQLException ex) {
            }
            System.out.println("Erro ao excluir: " + e.getMessage());
            return false;
        }
    }

    public boolean editarCompleto(Cliente cli) {
        try (Connection conn = Conexao.getConexao()) {
            conn.setAutoCommit(false);
            PreparedStatement psEnd = conn.prepareStatement("UPDATE endereco SET Rua=?, Cidade=?, Estado=?, CEP=? WHERE ID_Endereco=?");
            psEnd.setString(1, cli.getEndereco().getRua());
            psEnd.setString(2, cli.getEndereco().getCidade());
            psEnd.setString(3, cli.getEndereco().getEstado());
            psEnd.setString(4, cli.getEndereco().getCep());
            psEnd.setInt(5, cli.getEndereco().getIdEndereco());
            psEnd.executeUpdate();

            conn.prepareStatement("UPDATE cliente SET Nome='" + cli.getNome() + "' WHERE ID_Cliente=" + cli.getIdCliente()).executeUpdate();

            PreparedStatement psCont = conn.prepareStatement("UPDATE contato_cliente SET Telefone=?, Celular=?, Email=? WHERE ID_Cliente=?");
            psCont.setString(1, cli.getContato().getTelefone());
            psCont.setString(2, cli.getContato().getCelular());
            psCont.setString(3, cli.getContato().getEmail());
            psCont.setInt(4, cli.getIdCliente());
            psCont.executeUpdate();
            conn.commit();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao editar: " + e.getMessage());
            return false;
        }
    }

    public List<Cliente> buscarPorNome(String nomeBusca) {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT c.*, e.*, ct.* FROM cliente c INNER JOIN endereco e ON c.ID_Endereco = e.ID_Endereco LEFT JOIN contato_cliente ct ON c.ID_Cliente = ct.ID_Cliente WHERE c.Nome LIKE ?";
        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + nomeBusca + "%");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                lista.add(mapearCliente(rs));
            }
        } catch (SQLException ex) {
            System.out.println("Erro na busca: " + ex.getMessage());
        }
        return lista;
    }

    public Cliente buscarPorId(int id) {
        String sql = "SELECT c.*, e.*, ct.* FROM cliente c INNER JOIN endereco e ON c.ID_Endereco = e.ID_Endereco LEFT JOIN contato_cliente ct ON c.ID_Cliente = ct.ID_Cliente WHERE c.ID_Cliente = ?";
        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapearCliente(rs);
            }
        } catch (SQLException e) {
            System.out.println("Erro busca ID: " + e.getMessage());
        }
        return null;
    }

    // Método auxiliar para evitar repetição de código
    private Cliente mapearCliente(ResultSet rs) throws SQLException {
        Cliente cli = new Cliente();
        cli.setIdCliente(rs.getInt("ID_Cliente"));
        cli.setNome(rs.getString("Nome"));
        cli.getEndereco().setIdEndereco(rs.getInt("ID_Endereco"));
        cli.getEndereco().setRua(rs.getString("Rua"));
        cli.getEndereco().setCidade(rs.getString("Cidade"));
        cli.getEndereco().setEstado(rs.getString("Estado"));
        cli.getEndereco().setCep(rs.getString("CEP"));
        cli.getContato().setTelefone(rs.getString("Telefone"));
        cli.getContato().setCelular(rs.getString("Celular"));
        cli.getContato().setEmail(rs.getString("Email"));
        return cli;
    }
}
