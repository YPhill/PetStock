package br.com.casaracao.controller;

import br.com.casaracao.dao.FornecedorDAO;
import br.com.casaracao.model.Fornecedor;

public class FornecedorController {

    public String cadastrar(Fornecedor f) {
        if (f.getNomeFantasia().trim().isEmpty()) {
            return "Nome é obrigatório!";
        }
        if (f.getCnpj().trim().isEmpty()) {
            return "CNPJ é obrigatório!";
        }

        FornecedorDAO dao = new FornecedorDAO();
        if (dao.salvar(f)) {
            return "OK";
        } else {
            return "Erro ao salvar no banco.";
        }
    }
}
