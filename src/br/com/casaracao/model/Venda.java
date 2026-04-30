package br.com.casaracao.model;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class Venda {

    private int idVenda;
    private Date dataVenda;
    private double valorTotal;
    private Cliente cliente;
    private List<ItensVenda> itens;

    public Venda() {
        this.itens = new ArrayList<>();
    }

    public int getIdVenda() {
        return idVenda;
    }

    public void setIdVenda(int idVenda) {
        this.idVenda = idVenda;
    }

    public Date getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(Date dataVenda) {
        this.dataVenda = dataVenda;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<ItensVenda> getItens() {
        return itens;
    }

    public void setItens(List<ItensVenda> itens) {
        this.itens = itens;
    }

    public boolean isVendaSemCliente() {
        return cliente == null || cliente.getIdCliente() <= 0;
    }
}
