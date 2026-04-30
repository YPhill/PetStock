package br.com.casaracao.model;

public class Estoque {

    private Produto produto;
    private int quantidadeAtual;
    private String status;

    public Estoque() {
        this.produto = new Produto();
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public int getQuantidadeAtual() {
        return quantidadeAtual;
    }

    public void setQuantidadeAtual(int quantidadeAtual) {
        this.quantidadeAtual = quantidadeAtual;

        if (quantidadeAtual == 0) {
            this.status = "Zerado";
        } else if (quantidadeAtual <= 10) {
            this.status = "Baixo";
        } else {
            this.status = "OK";
        }
    }

    public String getStatus() {
        return status;
    }
}
