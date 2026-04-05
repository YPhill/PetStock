package br.com.casaracao.controller;

import br.com.casaracao.dao.FornecedorDAO;
import br.com.casaracao.dao.EnderecoDAO;
import br.com.casaracao.model.Fornecedor;
import br.com.casaracao.model.Endereco;

import java.util.List;

public class FornecedorController {

    // DAOs usados para manipular fornecedor e endereço no banco
    private FornecedorDAO fornecedorDAO = new FornecedorDAO();
    private EnderecoDAO enderecoDAO = new EnderecoDAO();

    //Cadastrar
    public boolean cadastrarFornecedor(String nomeFantasia, String cnpj, String contratoSocial,
                                       String rua, String cidade, String estado, String cep) {

        // Montando o endereço com os dados recebidos
        Endereco end = new Endereco();
        end.setRua(rua);
        end.setCidade(cidade);
        end.setEstado(estado);
        end.setCep(cep);

        // Montando o fornecedor
        Fornecedor f = new Fornecedor();
        f.setNomeFantasia(nomeFantasia);
        f.setCnpj(cnpj);
        f.setContratoSocial(contratoSocial);
        f.setEndereco(end);

        // Enviando para o DAO salvar
        int id = fornecedorDAO.inserir(f);

        // Se retornar ID válido, o cadastro funcionou
        return id != -1;
    }

    //Listar
    public List<Fornecedor> listarFornecedores() {
        
        // Repassando para o DAO
        return fornecedorDAO.listar();
    }

    //Editar
    public boolean editarFornecedor(Fornecedor f,
                                    String nomeFantasia, String cnpj, String contratoSocial,
                                    String rua, String cidade, String estado, String cep) {

        // Atualizando os dados principais
        f.setNomeFantasia(nomeFantasia);
        f.setCnpj(cnpj);
        f.setContratoSocial(contratoSocial);

        // Atualizando o endereço ligado ao fornecedor
        f.getEndereco().setRua(rua);
        f.getEndereco().setCidade(cidade);
        f.getEndereco().setEstado(estado);
        f.getEndereco().setCep(cep);

        // O DAO salva as alterações
        fornecedorDAO.atualizar(f);

        return true;
    }

    //Excluir
    public boolean excluirFornecedor(Fornecedor f) {
        
        // Enviando para o DAO deletar o fornecedor e seu endereço
        fornecedorDAO.deletar(f);
        return true;
    }
}
