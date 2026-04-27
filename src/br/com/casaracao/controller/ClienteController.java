package br.com.casaracao.controller;

import br.com.casaracao.dao.ClienteDAO;
import br.com.casaracao.model.*;

public class ClienteController {
    
    public String processarCadastro(String nome, String rua, String cidade, String estado, String cep, 
                                   String tel, String cel, String email) {
        
        // --- SUAS RESTRIÇÕES E VERIFICAÇÕES ---
        if (nome.trim().isEmpty()) return "O nome é obrigatório.";
        if (cep.replace("-", "").length() != 8) return "CEP inválido.";
        if (!email.contains("@")) return "Formato de e-mail inválido. Deve conter '@'";
        if (!email.contains(".")) return "Formato de e-mail inválido. Deve conter '.'";
        // Montagem do objeto (Reaproveitando a estrutura que você mandou)
        Cliente cli = new Cliente();
        cli.setNome(nome);
        
        cli.getEndereco().setRua(rua);
        cli.getEndereco().setCidade(cidade);
        cli.getEndereco().setEstado(estado);
        cli.getEndereco().setCep(cep);
        
        cli.getContato().setTelefone(tel);
        cli.getContato().setCelular(cel);
        cli.getContato().setEmail(email);

        ClienteDAO dao = new ClienteDAO();
        if (dao.salvarCompleto(cli)) {
            return "OK";
        } else {
            return "Erro ao gravar os dados. Verifique a conexão.";
        }
    }
    
    public String excluirCliente(br.com.casaracao.model.Cliente cli) {
    br.com.casaracao.dao.ClienteDAO dao = new br.com.casaracao.dao.ClienteDAO();
    if (dao.excluirCompleto(cli)) {
        return "OK";
    } else {
        return "Erro ao excluir o cliente do banco de dados.";
    }
}
}