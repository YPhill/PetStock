package br.com.casaracao.model;

public class Endereco {

    private int idEndereco;
    private String rua;
    private String cidade;
    private String estado;
    private String cep;

    public Endereco() {
        // Construtor vazio, usado quando o endereço for preenchido depois
    }

    public Endereco(int idEndereco, String rua, String cidade, String estado, String cep) {
        // Construtor completo usado quando carregamos dados do banco
        this.idEndereco = idEndereco;
        this.rua = rua;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
    }

    // Getters e Setters
    public int getIdEndereco() {
        return idEndereco;
    }

    public void setIdEndereco(int idEndereco) {
        this.idEndereco = idEndereco;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }
}
