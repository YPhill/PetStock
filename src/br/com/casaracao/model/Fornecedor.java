package br.com.casaracao.model;

public class Fornecedor {

    private int idFornecedor;
    private String nomeFantasia;
    private String cnpj;
    private String contratoSocial;
    private Endereco endereco = new Endereco(); // Novo
    private ContatoFornecedor contato = new ContatoFornecedor(); // Novo

    // Getters e Setters
    public int getIdFornecedor() {
        return idFornecedor;
    }

    public void setIdFornecedor(int idFornecedor) {
        this.idFornecedor = idFornecedor;
    }

    public String getNomeFantasia() {
        return nomeFantasia;
    }

    public void setNomeFantasia(String nomeFantasia) {
        this.nomeFantasia = nomeFantasia;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getContratoSocial() {
        return contratoSocial;
    }

    public void setContratoSocial(String contratoSocial) {
        this.contratoSocial = contratoSocial;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public ContatoFornecedor getContato() {
        return contato;
    }

    @Override
    public String toString() {
        return this.getNomeFantasia();
    }
}
