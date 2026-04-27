package br.com.casaracao.model;

public class ContatoCliente {

    private int idContato;
    private String telefone;
    private String celular;
    private String email;

    // Guardando o ID do cliente que o contato pertence
    private int idCliente;

    public ContatoCliente() {
        // Construtor vazio, usado quando o contato for preenchido depois
    }

    public ContatoCliente(int idContato, String telefone, String celular, String email) {
        // Construtor usado principalmente quando os dados vêm do banco
        this.idContato = idContato;
        this.telefone = telefone;
        this.celular = celular;
        this.email = email;
    }

    // Getters e Setters
    public int getIdContato() {
        return idContato;
    }

    public void setIdContato(int idContato) {
        this.idContato = idContato;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Relacionamento com cliente (somente pelo ID)
    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

}
