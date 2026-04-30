package br.com.casaracao.controller;

import br.com.casaracao.dao.RelatorioVendaDAO;
import br.com.casaracao.model.RelatorioItemVenda;
import br.com.casaracao.model.RelatorioVenda;

import java.sql.Date;
import java.util.List;

public class RelatorioVendaController {

    private final RelatorioVendaDAO relatorioVendaDAO;

    public RelatorioVendaController() {
        this.relatorioVendaDAO = new RelatorioVendaDAO();
    }

    public List<RelatorioVenda> listarTodas() {
        return relatorioVendaDAO.listarTodas();
    }

    public List<RelatorioVenda> filtrarPorPeriodo(Date dataInicial, Date dataFinal) {
        if (dataInicial == null || dataFinal == null) {
            return listarTodas();
        }

        if (dataInicial.after(dataFinal)) {
            return listarTodas();
        }

        return relatorioVendaDAO.filtrarPorPeriodo(dataInicial, dataFinal);
    }

    public List<RelatorioItemVenda> buscarItensDaVenda(int idVenda) {
        if (idVenda <= 0) {
            return null;
        }

        return relatorioVendaDAO.buscarItensDaVenda(idVenda);
    }

    public String excluirVenda(int idVenda) {
        if (idVenda <= 0) {
            return "Selecione uma venda.";
        }

        boolean sucesso = relatorioVendaDAO.excluirVenda(idVenda);

        if (sucesso) {
            return "OK";
        }

        return "Erro ao excluir venda.";
    }
}
