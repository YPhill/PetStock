package br.com.casaracao.controller;

import br.com.casaracao.dao.VendaDAO;
import br.com.casaracao.model.ItensVenda;
import br.com.casaracao.model.Venda;

public class VendaController {

    private final VendaDAO vendaDAO;

    public VendaController() {
        this.vendaDAO = new VendaDAO();
    }

    public String finalizarVenda(Venda venda) {
        if (venda == null) {
            return "Venda inválida.";
        }

        if (venda.getItens() == null || venda.getItens().isEmpty()) {
            return "Adicione pelo menos um produto à venda.";
        }

        for (ItensVenda item : venda.getItens()) {
            if (item.getProduto() == null || item.getProduto().getIdProduto() <= 0) {
                return "Existe um produto inválido na venda.";
            }

            if (item.getQuantidade() <= 0) {
                return "A quantidade dos produtos deve ser maior que zero.";
            }

            if (item.getPrecoUnitario() <= 0) {
                return "O preço unitário dos produtos deve ser maior que zero.";
            }
        }

        venda.setValorTotal(calcularTotal(venda));

        boolean sucesso = vendaDAO.salvar(venda);

        if (sucesso) {
            return "OK";
        }

        return "Não foi possível finalizar a venda. Verifique o estoque dos produtos.";
    }

    public double calcularTotal(Venda venda) {
        double total = 0;

        if (venda == null || venda.getItens() == null) {
            return total;
        }

        for (ItensVenda item : venda.getItens()) {
            total += item.getSubtotal();
        }

        return total;
    }
}
