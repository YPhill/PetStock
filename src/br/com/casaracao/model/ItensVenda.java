package br.com.casaracao.model;

public class ItensVenda {

    private int idItensVenda;
    private int quantidade;
    private double precoUnitario;

    // Cada item pertence a um produto e está ligado a uma venda específica
    private Produto produto;
    private Venda venda;

    public ItensVenda() {
        // Construtor vazio para quando os dados forem preenchidos
    }

    public ItensVenda(int idItensVenda, int quantidade, double precoUnitario,
                      Produto produto, Venda venda) {
        // Construtor completo, usado principalmente quando os dados vêm do banco
        this.idItensVenda = idItensVenda;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
        this.produto = produto;
        this.venda = venda;
    }

    // Getters e Setters
    public int getIdItensVenda() {
        return idItensVenda;
    }

    public void setIdItensVenda(int idItensVenda) {
        this.idItensVenda = idItensVenda;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public Venda getVenda() {
        return venda;
    }

    public void setVenda(Venda venda) {
        this.venda = venda;
    }
}
