package br.com.casaracao.model;

public class Fornecedor {

    private int idFornecedor;
    private String nomeFantasia;
    private String cnpj;
    private String contratoSocial;

    // Cada fornecedor possui um endereço
    private Endereco endereco;

    public Fornecedor() {
        // Construtor vazio, usado quando os dados forem preenchidos depois
    }

    public Fornecedor(int idFornecedor, String nomeFantasia, String cnpj,
                      String contratoSocial, Endereco endereco) {
        // Construtor completo, usado quando carregamos os dados do banco
        this.idFornecedor = idFornecedor;
        this.nomeFantasia = nomeFantasia;
        this.cnpj = cnpj;
        this.contratoSocial = contratoSocial;
        this.endereco = endereco;
    }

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

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    @Override
    public String toString() {
        // String Usada pelo ComboBox para exibir o nome do fornecedor
        return nomeFantasia;
    }
}
