package br.com.casaracao.dao;

import br.com.casaracao.connection.Conexao;
import br.com.casaracao.model.*;
import java.sql.*;

public class ClienteDAO {

    public boolean salvarCompleto(Cliente cli) {
        Connection conn = null;
        try {
            conn = Conexao.getConexao();
            conn.setAutoCommit(false); // Garante que ou salva tudo ou nada

            // 1. Inserir Endereço (Tabela: endereco)
            String sqlEnd = "INSERT INTO endereco (Rua, Cidade, Estado, CEP) VALUES (?,?,?,?)";
            PreparedStatement psEnd = conn.prepareStatement(sqlEnd, Statement.RETURN_GENERATED_KEYS);
            psEnd.setString(1, cli.getEndereco().getRua());
            psEnd.setString(2, cli.getEndereco().getCidade());
            psEnd.setString(3, cli.getEndereco().getEstado());
            psEnd.setString(4, cli.getEndereco().getCep());
            psEnd.executeUpdate();

            ResultSet rsEnd = psEnd.getGeneratedKeys();
            int idEnd = 0;
            if (rsEnd.next()) {
                idEnd = rsEnd.getInt(1);
            }

            // 2. Inserir Cliente (Tabela: cliente)
            String sqlCli = "INSERT INTO cliente (Nome, ID_Endereco) VALUES (?,?)";
            PreparedStatement psCli = conn.prepareStatement(sqlCli, Statement.RETURN_GENERATED_KEYS);
            psCli.setString(1, cli.getNome());
            psCli.setInt(2, idEnd);
            psCli.executeUpdate();

            ResultSet rsCli = psCli.getGeneratedKeys();
            int idCli = 0;
            if (rsCli.next()) {
                idCli = rsCli.getInt(1);
            }

            // 3. Inserir Contato (Tabela: contato_cliente)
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

    public java.util.List<br.com.casaracao.model.Cliente> listarTodos() {
        java.util.List<br.com.casaracao.model.Cliente> lista = new java.util.ArrayList<>();

        // SQL que une as 3 tabelas usando os IDs que você definiu no script
        String sql = "SELECT c.ID_Cliente, c.Nome, " +
             "e.ID_Endereco, e.Rua, e.Cidade, e.Estado, e.CEP, " + // Adicionado ID_Endereco
             "ct.ID_Contato, ct.Telefone, ct.Celular, ct.Email " + // Adicionado ID_Contato
             "FROM cliente c " +
             "INNER JOIN endereco e ON c.ID_Endereco = e.ID_Endereco " +
             "LEFT JOIN contato_cliente ct ON c.ID_Cliente = ct.ID_Cliente";

        try (java.sql.Connection conn = br.com.casaracao.connection.Conexao.getConexao(); java.sql.PreparedStatement stmt = conn.prepareStatement(sql); java.sql.ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                br.com.casaracao.model.Cliente cli = new br.com.casaracao.model.Cliente();
                cli.setIdCliente(rs.getInt("ID_Cliente"));
                cli.setNome(rs.getString("Nome"));

                // Preenchendo o objeto Endereco do Cliente
                cli.getEndereco().setIdEndereco(rs.getInt("ID_Endereco"));
                cli.getEndereco().setRua(rs.getString("Rua"));
                cli.getEndereco().setCidade(rs.getString("Cidade"));
                cli.getEndereco().setEstado(rs.getString("Estado"));
                cli.getEndereco().setCep(rs.getString("CEP"));

                // Preenchendo o objeto Contato do Cliente
                cli.getContato().setIdContato(rs.getInt("ID_Contato"));
                cli.getContato().setTelefone(rs.getString("Telefone"));
                cli.getContato().setCelular(rs.getString("Celular"));
                cli.getContato().setEmail(rs.getString("Email"));

                lista.add(cli);
            }
        } catch (java.sql.SQLException ex) {
            System.out.println("Erro ao listar: " + ex.getMessage());
        }
        return lista;
    }
    
    public boolean excluirCompleto(br.com.casaracao.model.Cliente cli) {
    java.sql.Connection conn = null;
    try {
        conn = br.com.casaracao.connection.Conexao.getConexao();
        conn.setAutoCommit(false); // Transação: ou apaga tudo ou nada

        // 1. Apagar o Contato primeiro (ele depende do ID_Cliente)
        String sqlCont = "DELETE FROM contato_cliente WHERE ID_Cliente = ?";
        java.sql.PreparedStatement psCont = conn.prepareStatement(sqlCont);
        psCont.setInt(1, cli.getIdCliente());
        psCont.executeUpdate();

        // 2. Apagar o Cliente (ele depende do ID_Endereco)
        String sqlCli = "DELETE FROM cliente WHERE ID_Cliente = ?";
        java.sql.PreparedStatement psCli = conn.prepareStatement(sqlCli);
        psCli.setInt(1, cli.getIdCliente());
        psCli.executeUpdate();

        // 3. Apagar o Endereço por último
        String sqlEnd = "DELETE FROM endereco WHERE ID_Endereco = ?";
        java.sql.PreparedStatement psEnd = conn.prepareStatement(sqlEnd);
        psEnd.setInt(1, cli.getEndereco().getIdEndereco());
        psEnd.executeUpdate();

        conn.commit();
        return true;
    } catch (java.sql.SQLException e) {
        try { if (conn != null) conn.rollback(); } catch (java.sql.SQLException ex) { }
        System.out.println("Erro ao excluir: " + e.getMessage());
        return false;
    }
}
    
    public boolean editarCompleto(br.com.casaracao.model.Cliente cli) {
    java.sql.Connection conn = null;
    try {
        conn = br.com.casaracao.connection.Conexao.getConexao();
        conn.setAutoCommit(false);

        // 1. Atualizar Endereço
        String sqlEnd = "UPDATE endereco SET Rua=?, Cidade=?, Estado=?, CEP=? WHERE ID_Endereco=?";
        java.sql.PreparedStatement psEnd = conn.prepareStatement(sqlEnd);
        psEnd.setString(1, cli.getEndereco().getRua());
        psEnd.setString(2, cli.getEndereco().getCidade());
        psEnd.setString(3, cli.getEndereco().getEstado());
        psEnd.setString(4, cli.getEndereco().getCep());
        psEnd.setInt(5, cli.getEndereco().getIdEndereco());
        psEnd.executeUpdate();

        // 2. Atualizar Cliente (Nome)
        String sqlCli = "UPDATE cliente SET Nome=? WHERE ID_Cliente=?";
        java.sql.PreparedStatement psCli = conn.prepareStatement(sqlCli);
        psCli.setString(1, cli.getNome());
        psCli.setInt(2, cli.getIdCliente());
        psCli.executeUpdate();

        // 3. Atualizar Contato
        String sqlCont = "UPDATE contato_cliente SET Telefone=?, Celular=?, Email=? WHERE ID_Cliente=?";
        java.sql.PreparedStatement psCont = conn.prepareStatement(sqlCont);
        psCont.setString(1, cli.getContato().getTelefone());
        psCont.setString(2, cli.getContato().getCelular());
        psCont.setString(3, cli.getContato().getEmail());
        psCont.setInt(4, cli.getIdCliente());
        psCont.executeUpdate();

        conn.commit();
        return true;
    } catch (java.sql.SQLException e) {
        try { if (conn != null) conn.rollback(); } catch (java.sql.SQLException ex) {}
        System.out.println("Erro ao editar: " + e.getMessage());
        return false;
    }
}
    
    public java.util.List<br.com.casaracao.model.Cliente> buscarPorNome(String nomeBusca) {
    java.util.List<br.com.casaracao.model.Cliente> lista = new java.util.ArrayList<>();
    
    // SQL com JOIN para trazer os dados completos mesmo na busca
    String sql = "SELECT c.ID_Cliente, c.Nome, " +
                 "e.ID_Endereco, e.Rua, e.Cidade, e.Estado, e.CEP, " +
                 "ct.ID_Contato, ct.Telefone, ct.Celular, ct.Email " +
                 "FROM cliente c " +
                 "INNER JOIN endereco e ON c.ID_Endereco = e.ID_Endereco " +
                 "LEFT JOIN contato_cliente ct ON c.ID_Cliente = ct.ID_Cliente " +
                 "WHERE c.Nome LIKE ?"; // O '?' será preenchido com o texto da busca

    try (java.sql.Connection conn = br.com.casaracao.connection.Conexao.getConexao();
         java.sql.PreparedStatement stmt = conn.prepareStatement(sql)) {

        // O '%' antes e depois faz o SQL buscar em qualquer parte do nome
        stmt.setString(1, "%" + nomeBusca + "%");
        java.sql.ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            br.com.casaracao.model.Cliente cli = new br.com.casaracao.model.Cliente();
            cli.setIdCliente(rs.getInt("ID_Cliente"));
            cli.setNome(rs.getString("Nome"));

            // Preenchendo Endereço
            cli.getEndereco().setIdEndereco(rs.getInt("ID_Endereco"));
            cli.getEndereco().setRua(rs.getString("Rua"));
            cli.getEndereco().setCidade(rs.getString("Cidade"));
            cli.getEndereco().setEstado(rs.getString("Estado"));
            cli.getEndereco().setCep(rs.getString("CEP"));

            // Preenchendo Contato
            cli.getContato().setIdContato(rs.getInt("ID_Contato"));
            cli.getContato().setTelefone(rs.getString("Telefone"));
            cli.getContato().setCelular(rs.getString("Celular"));
            cli.getContato().setEmail(rs.getString("Email"));

            lista.add(cli);
        }
    } catch (java.sql.SQLException ex) {
        System.out.println("Erro ao buscar cliente: " + ex.getMessage());
    }
    return lista;
}
}
