package br.com.casaracao.model;

import java.util.Date;

public class Venda {

    private int idVenda;
    private Date dataVenda;
    private double valorTotal;

    // Cada venda pertence a um cliente
    private Cliente cliente;

    public Venda() {
        // Construtor vazio usado quando os dados forem preenchidos depois
    }

    public Venda(int idVenda, Date dataVenda, double valorTotal, Cliente cliente) {
        // Construtor completo usado principalmente ao montar objetos vindos do banco
        this.idVenda = idVenda;
        this.dataVenda = dataVenda;
        this.valorTotal = valorTotal;
        this.cliente = cliente;
    }

    // Getters e setters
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
}
