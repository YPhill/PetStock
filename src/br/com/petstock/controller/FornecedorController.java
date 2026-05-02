package br.com.petstock.controller;

import br.com.petstock.dao.FornecedorDAO;
import br.com.petstock.model.Fornecedor;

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
