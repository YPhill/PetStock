package br.com.casaracao.controller;

import br.com.casaracao.dao.EstoqueDAO;
import br.com.casaracao.model.Estoque;

import java.util.List;

public class EstoqueController {

    private final EstoqueDAO estoqueDAO;

    public EstoqueController() {
        this.estoqueDAO = new EstoqueDAO();
    }

    public List<Estoque> listarTodos() {
        return estoqueDAO.listarTodos();
    }

    public List<Estoque> pesquisarPorNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return listarTodos();
        }

        return estoqueDAO.pesquisarPorNome(nome.trim());
    }

    public String registrarEntrada(int idProduto, String quantidadeTexto) {
        int quantidade = converterQuantidade(quantidadeTexto);

        if (idProduto <= 0) {
            return "Selecione um produto na tabela.";
        }

        if (quantidade <= 0) {
            return "Informe uma quantidade maior que zero.";
        }

        boolean sucesso = estoqueDAO.entrada(idProduto, quantidade);

        if (sucesso) {
            return "OK";
        }

        return "Erro ao registrar entrada no estoque.";
    }

    public String registrarSaida(int idProduto, String quantidadeTexto) {
        int quantidade = converterQuantidade(quantidadeTexto);

        if (idProduto <= 0) {
            return "Selecione um produto na tabela.";
        }

        if (quantidade <= 0) {
            return "Informe uma quantidade maior que zero.";
        }

        boolean sucesso = estoqueDAO.saida(idProduto, quantidade);

        if (sucesso) {
            return "OK";
        }

        return "Não foi possível registrar a saída. Verifique se há estoque suficiente.";
    }

    public String ajustarQuantidade(int idProduto, String quantidadeTexto) {
        int quantidade = converterQuantidade(quantidadeTexto);

        if (idProduto <= 0) {
            return "Selecione um produto na tabela.";
        }

        if (quantidade < 0) {
            return "A quantidade não pode ser negativa.";
        }

        boolean sucesso = estoqueDAO.ajustarQuantidade(idProduto, quantidade);

        if (sucesso) {
            return "OK";
        }

        return "Erro ao ajustar a quantidade do estoque.";
    }

    private int converterQuantidade(String quantidadeTexto) {
        try {
            if (quantidadeTexto == null || quantidadeTexto.trim().isEmpty()) {
                return -1;
            }

            return Integer.parseInt(quantidadeTexto.trim());

        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
