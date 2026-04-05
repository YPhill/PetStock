package br.com.casaracao.model;

public class Estoque {

    private int idEstoque;
    private int quantidadeAtual;

    // Cada registro de estoque está sempre ligado a um produto
    private Produto produto;

    public Estoque() {
        // Construtor vazio, usado quando as informações forem preenchidas depois
    }

    public Estoque(int idEstoque, int quantidadeAtual, Produto produto) {
        // Construtor completo usado quando montamos o objeto vindo do banco
        this.idEstoque = idEstoque;
        this.quantidadeAtual = quantidadeAtual;
        this.produto = produto;
    }

    // Getters e Setters
    public int getIdEstoque() {
        return idEstoque;
    }

    public void setIdEstoque(int idEstoque) {
        this.idEstoque = idEstoque;
    }

    public int getQuantidadeAtual() {
        return quantidadeAtual;
    }

    public void setQuantidadeAtual(int quantidadeAtual) {
        this.quantidadeAtual = quantidadeAtual;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }
}
