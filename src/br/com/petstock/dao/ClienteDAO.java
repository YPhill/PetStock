package br.com.petstock.dao;

import br.com.petstock.connection.Conexao;
import br.com.petstock.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    // Salva endereço, cliente e contato em uma única transação
    public boolean salvarCompleto(Cliente cli) {
        String sqlEndereco = "INSERT INTO endereco (Rua, Cidade, Estado, CEP) VALUES (?, ?, ?, ?)";
        String sqlCliente = "INSERT INTO cliente (Nome, ID_Endereco) VALUES (?, ?)";
        String sqlContato = "INSERT INTO contato_cliente (Telefone, Celular, Email, ID_Cliente) VALUES (?, ?, ?, ?)";

        Connection conn = null;

        try {
            conn = Conexao.getConexao();
            conn.setAutoCommit(false);

            int idEndereco = inserirEndereco(conn, sqlEndereco, cli);
            int idCliente = inserirCliente(conn, sqlCliente, cli, idEndereco);

            inserirContato(conn, sqlContato, cli, idCliente);

            conn.commit();
            return true;

        } catch (SQLException e) {
            desfazerTransacao(conn);
            System.out.println("Erro ao salvar cliente: " + e.getMessage());
            return false;

        } finally {
            fecharConexao(conn);
        }
    }

    // Lista todos os clientes com endereço e contato
    public List<Cliente> listarTodos() {
        String sql = """
            SELECT 
                c.ID_Cliente,
                c.Nome,
                e.ID_Endereco,
                e.Rua,
                e.Cidade,
                e.Estado,
                e.CEP,
                ct.ID_Contato,
                ct.Telefone,
                ct.Celular,
                ct.Email
            FROM cliente c
            INNER JOIN endereco e ON c.ID_Endereco = e.ID_Endereco
            LEFT JOIN contato_cliente ct ON c.ID_Cliente = ct.ID_Cliente
        """;

        List<Cliente> lista = new ArrayList<>();

        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearCliente(rs));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar clientes: " + e.getMessage());
        }

        return lista;
    }

    // Busca clientes pelo nome digitado
    public List<Cliente> buscarPorNome(String nomeBusca) {
        String sql = """
            SELECT 
                c.ID_Cliente,
                c.Nome,
                e.ID_Endereco,
                e.Rua,
                e.Cidade,
                e.Estado,
                e.CEP,
                ct.ID_Contato,
                ct.Telefone,
                ct.Celular,
                ct.Email
            FROM cliente c
            INNER JOIN endereco e ON c.ID_Endereco = e.ID_Endereco
            LEFT JOIN contato_cliente ct ON c.ID_Cliente = ct.ID_Cliente
            WHERE c.Nome LIKE ?
        """;

        List<Cliente> lista = new ArrayList<>();

        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + nomeBusca + "%");

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearCliente(rs));
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar cliente por nome: " + e.getMessage());
        }

        return lista;
    }

    // Busca um cliente específico pelo ID
    public Cliente buscarPorId(int id) {
        String sql = """
            SELECT 
                c.ID_Cliente,
                c.Nome,
                e.ID_Endereco,
                e.Rua,
                e.Cidade,
                e.Estado,
                e.CEP,
                ct.ID_Contato,
                ct.Telefone,
                ct.Celular,
                ct.Email
            FROM cliente c
            INNER JOIN endereco e ON c.ID_Endereco = e.ID_Endereco
            LEFT JOIN contato_cliente ct ON c.ID_Cliente = ct.ID_Cliente
            WHERE c.ID_Cliente = ?
        """;

        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearCliente(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar cliente por ID: " + e.getMessage());
        }

        return null;
    }

    // Atualiza endereço, cliente e contato
    public boolean editarCompleto(Cliente cli) {
        String sqlEndereco = """
            UPDATE endereco 
            SET Rua = ?, Cidade = ?, Estado = ?, CEP = ?
            WHERE ID_Endereco = ?
        """;

        String sqlCliente = """
            UPDATE cliente 
            SET Nome = ?
            WHERE ID_Cliente = ?
        """;

        String sqlContato = """
            UPDATE contato_cliente 
            SET Telefone = ?, Celular = ?, Email = ?
            WHERE ID_Cliente = ?
        """;

        Connection conn = null;

        try {
            conn = Conexao.getConexao();
            conn.setAutoCommit(false);

            atualizarEndereco(conn, sqlEndereco, cli);
            atualizarCliente(conn, sqlCliente, cli);
            atualizarContato(conn, sqlContato, cli);

            conn.commit();
            return true;

        } catch (SQLException e) {
            desfazerTransacao(conn);
            System.out.println("Erro ao editar cliente: " + e.getMessage());
            return false;

        } finally {
            fecharConexao(conn);
        }
    }

    // Exclui contato, cliente e endereço na ordem correta
    public boolean excluirCompleto(Cliente cli) {
        String sqlContato = "DELETE FROM contato_cliente WHERE ID_Cliente = ?";
        String sqlCliente = "DELETE FROM cliente WHERE ID_Cliente = ?";
        String sqlEndereco = "DELETE FROM endereco WHERE ID_Endereco = ?";

        Connection conn = null;

        try {
            conn = Conexao.getConexao();
            conn.setAutoCommit(false);

            excluirPorId(conn, sqlContato, cli.getIdCliente());
            excluirPorId(conn, sqlCliente, cli.getIdCliente());
            excluirPorId(conn, sqlEndereco, cli.getEndereco().getIdEndereco());

            conn.commit();
            return true;

        } catch (SQLException e) {
            desfazerTransacao(conn);
            System.out.println("Erro ao excluir cliente: " + e.getMessage());
            return false;

        } finally {
            fecharConexao(conn);
        }
    }

    // Insere o endereço e retorna o ID gerado
    private int inserirEndereco(Connection conn, String sql, Cliente cli) throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, cli.getEndereco().getRua());
            stmt.setString(2, cli.getEndereco().getCidade());
            stmt.setString(3, cli.getEndereco().getEstado());
            stmt.setString(4, cli.getEndereco().getCep());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    // Insere o cliente e retorna o ID gerado
    private int inserirCliente(Connection conn, String sql, Cliente cli, int idEndereco) throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, cli.getNome());
            stmt.setInt(2, idEndereco);

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    // Insere o contato do cliente
    private void inserirContato(Connection conn, String sql, Cliente cli, int idCliente) throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cli.getContato().getTelefone());
            stmt.setString(2, cli.getContato().getCelular());
            stmt.setString(3, cli.getContato().getEmail());
            stmt.setInt(4, idCliente);

            stmt.executeUpdate();
        }
    }

    // Atualiza os dados de endereço
    private void atualizarEndereco(Connection conn, String sql, Cliente cli) throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cli.getEndereco().getRua());
            stmt.setString(2, cli.getEndereco().getCidade());
            stmt.setString(3, cli.getEndereco().getEstado());
            stmt.setString(4, cli.getEndereco().getCep());
            stmt.setInt(5, cli.getEndereco().getIdEndereco());

            stmt.executeUpdate();
        }
    }

    // Atualiza os dados principais do cliente
    private void atualizarCliente(Connection conn, String sql, Cliente cli) throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cli.getNome());
            stmt.setInt(2, cli.getIdCliente());

            stmt.executeUpdate();
        }
    }

    // Atualiza os dados de contato
    private void atualizarContato(Connection conn, String sql, Cliente cli) throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cli.getContato().getTelefone());
            stmt.setString(2, cli.getContato().getCelular());
            stmt.setString(3, cli.getContato().getEmail());
            stmt.setInt(4, cli.getIdCliente());

            stmt.executeUpdate();
        }
    }

    // Exclui um registro usando seu ID
    private void excluirPorId(Connection conn, String sql, int id) throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    // Converte o resultado do banco em objeto Cliente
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

    // Desfaz a transação em caso de erro
    private void desfazerTransacao(Connection conn) {
        if (conn != null) {
            try {
                conn.rollback();
            } catch (SQLException e) {
                System.out.println("Erro ao desfazer transação: " + e.getMessage());
            }
        }
    }

    // Fecha a conexão e restaura o auto commit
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
