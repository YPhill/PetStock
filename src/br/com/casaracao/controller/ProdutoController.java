package br.com.casaracao.controller;

import br.com.casaracao.dao.ProdutoDAO;
import br.com.casaracao.dao.FornecedorDAO;
import br.com.casaracao.model.Produto;
import br.com.casaracao.model.Fornecedor;

import java.util.Date;
import java.util.List;

public class ProdutoController {

    // DAOs usados para manipular produtos/fornecedores
    private ProdutoDAO produtoDAO = new ProdutoDAO();
    private FornecedorDAO fornecedorDAO = new FornecedorDAO();

    // Cadastrar
    public boolean cadastrarProduto(String nome, String categoria, double preco, String marca,
                                    Date validade, Fornecedor fornecedor) {

        // Montando o objeto produto com os dados da tela
        Produto p = new Produto();
        p.setNome(nome);
        p.setCategoria(categoria);
        p.setPreco(preco);
        p.setMarca(marca);
        p.setValidade(validade);
        p.setFornecedor(fornecedor);

        // Enviando para o DAO salvar e retorna se deu certo ou não
        return produtoDAO.inserir(p) != -1;
    }

    // Listar
    public List<Produto> listarProdutos() {
        // Apenas repassa a chamada para o DAO
        return produtoDAO.listar();
    }

    // Editar
    public boolean editarProduto(Produto p, String nome, String categoria, double preco,
                                 String marca, Date validade, Fornecedor fornecedor) {

        // Atualizando o objeto com os novos dados
        p.setNome(nome);
        p.setCategoria(categoria);
        p.setPreco(preco);
        p.setMarca(marca);
        p.setValidade(validade);
        p.setFornecedor(fornecedor);

        // Salva as mudanças no banco
        produtoDAO.atualizar(p);

        return true;
    }

    // Excluir
    public boolean excluirProduto(Produto p) {
        // Exclui o produto pelo ID
        produtoDAO.deletar(p.getIdProduto());
        return true;
    }

    // Listar fornecedores (para preencher ComboBox na tela)
    public List<Fornecedor> listarFornecedores() {
        return fornecedorDAO.listar();
    }
}
