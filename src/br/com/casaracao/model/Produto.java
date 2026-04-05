package br.com.casaracao.model;

import java.util.Date;

public class Produto {

    private int idProduto;
    private String nome;
    private String categoria;
    private double preco;
    private String marca;

    // Data de validade do produto
    private Date validade;

    // Todo produto pertence a um fornecedor
    private Fornecedor fornecedor;

    public Produto() {
        // Construtor vazio, usado quando o produto for preenchido depois
    }

    public Produto(int idProduto, String nome, String categoria, double preco,
                   String marca, Date validade, Fornecedor fornecedor) {
        // Construtor completo usado ao montar objetos vindos do banco
        this.idProduto = idProduto;
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.marca = marca;
        this.validade = validade;
        this.fornecedor = fornecedor;
    }

    // Getters e Setters
    public int getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(int idProduto) {
        this.idProduto = idProduto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Date getValidade() {
        return validade;
    }

    public void setValidade(Date validade) {
        this.validade = validade;
    }

    public Fornecedor getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(Fornecedor fornecedor) {
        this.fornecedor = fornecedor;
    }

    @Override
    public String toString() {
        // String para exibir o nome do produto no ComboBox
        return nome;
    }
}
