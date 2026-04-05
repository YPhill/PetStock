package br.com.casaracao.model;

public class Cliente {

    private int idCliente;
    private String nome;
    private Endereco endereco; // Objeto Endereco
    private Contato contato;   // Objeto Contato

    public Cliente() {
        this.endereco = new Endereco();
        this.contato = new Contato();
    }

    // Getters e Setters
    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Contato getContato() {
        return contato;
    }

    public void setContato(Contato contato) {
        this.contato = contato;
    }
}
