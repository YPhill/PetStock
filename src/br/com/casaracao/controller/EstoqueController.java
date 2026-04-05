package br.com.casaracao.controller;

import br.com.casaracao.dao.EstoqueDAO;
import br.com.casaracao.dao.ProdutoDAO;
import br.com.casaracao.model.Estoque;
import br.com.casaracao.model.Produto;

import java.util.List;

public class EstoqueController {

    // DAOs para acessar os dados no banco
    private EstoqueDAO estoqueDAO = new EstoqueDAO();
    private ProdutoDAO produtoDAO = new ProdutoDAO();

    //Cadastrar
    public boolean cadastrarEstoque(int quantidade, Produto produto) {

        // Verificando se já existe estoque cadastrado para este produto
        Estoque existente = estoqueDAO.buscarPorProduto(produto.getIdProduto());

        if (existente != null) {
            // Se existir, só adiciona quantidade nova
            estoqueDAO.adicionarQuantidade(produto.getIdProduto(), quantidade);
            return true;
        }

        // Se não existir, cria um novo registro de estoque
        Estoque e = new Estoque();
        e.setQuantidadeAtual(quantidade);
        e.setProduto(produto);

        int id = estoqueDAO.inserir(e);

        // Se o DAO retornar um ID válido, deu certo
        return id != -1;
    }
    

    //listar
    public List<Estoque> listarEstoque() {
        return estoqueDAO.listar();
    }

    //editar
    public boolean editarEstoque(Estoque e, int quantidade, Produto produto) {

        // Atualiza os dados já existente
        e.setQuantidadeAtual(quantidade);
        e.setProduto(produto);

        // Salvando as mudanças no banco
        estoqueDAO.atualizar(e);
        return true;
    }

    //excluir
    public boolean excluirEstoque(int idEstoque) {
        
        // Exclui o registro de estoque pelo ID
        estoqueDAO.deletar(idEstoque);
        return true;
    }

    //buscar produto (estoque pelo ID do produto)
    public Estoque buscarPorProduto(int idProduto) {
        return estoqueDAO.buscarPorProduto(idProduto);
    }

    //Adicionar e reduzir Quantidade de um produto
    public void adicionarQuantidade(int idProduto, int qtd) {
        estoqueDAO.adicionarQuantidade(idProduto, qtd);
    }

    public void reduzirQuantidade(int idProduto, int qtd) {
        estoqueDAO.removerQuantidade(idProduto, qtd);
    }

    //Listar produtos disponíveis (usado na tela)
    public List<Produto> listarProdutos() {
        return produtoDAO.listar();
    }

    //Buscar produto pelo ID
    public Produto buscarProdutoPorId(int id) {
        return produtoDAO.buscarPorId(id);
    }
}
