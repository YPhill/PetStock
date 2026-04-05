package br.com.casaracao.controller;

import br.com.casaracao.dao.VendaDAO;
import br.com.casaracao.dao.ItensVendaDAO;
import br.com.casaracao.dao.ProdutoDAO;
import br.com.casaracao.dao.EstoqueDAO;

import br.com.casaracao.model.Cliente;
import br.com.casaracao.model.Venda;
import br.com.casaracao.model.Produto;
import br.com.casaracao.model.ItensVenda;
import br.com.casaracao.model.Estoque;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class VendaController {
    
    /*

    private VendaDAO vendaDAO = new VendaDAO();
    private ItensVendaDAO itensVendaDAO = new ItensVendaDAO();
    private ProdutoDAO produtoDAO = new ProdutoDAO();
    private EstoqueDAO estoqueDAO = new EstoqueDAO();

    // Lista temporária armazenada enquanto a venda não é finalizada
    private List<ItensVenda> itensTemporarios = new ArrayList<>();

    private Cliente clienteSelecionado;
    private double valorTotal = 0;

    //Escolher cliente da tela venda 1
    public void selecionarCliente(Cliente c) {
        this.clienteSelecionado = c;
    }

    public Cliente getClienteSelecionado() {
        return this.clienteSelecionado;
    }

    //Adicionar item da tela venda 2
    public boolean adicionarItem(int idProduto, int quantidade) {

        Produto p = produtoDAO.buscarPorId(idProduto);
        Estoque e = estoqueDAO.buscarPorProduto(idProduto);

        if (p == null || e == null) {
            System.out.println("Erro: Produto ou estoque não encontrado.");
            return false;
        }

        // Verificar estoque
        if (quantidade > e.getQuantidadeAtual()) {
            System.out.println("Quantidade insuficiente em estoque!");
            return false;
        }

        double precoUnitario = p.getPreco();

        ItensVenda item = new ItensVenda();
        item.setProduto(p);
        item.setQuantidade(quantidade);
        item.setPrecoUnitario(precoUnitario);

        // Adicionar lista temporária
        itensTemporarios.add(item);

        // Atualizar valor total
        valorTotal += precoUnitario * quantidade;

        return true;
    }

//Remover
    public void removerItem(ItensVenda item) {
        itensTemporarios.remove(item);
        valorTotal -= item.getPrecoUnitario() * item.getQuantidade();
    }

//Listar Itens Tabela
    public List<ItensVenda> listarItensTemporarios() {
        return itensTemporarios;
    }

    public double getValorTotal() {
        return valorTotal;
    }

//finalizar venda
    public boolean finalizarVenda() {

        if (clienteSelecionado == null) {
            System.out.println("Nenhum cliente selecionado!");
            return false;
        }

        if (itensTemporarios.isEmpty()) {
            System.out.println("Nenhum item na venda!");
            return false;
        }

        // Criar venda
        Venda v = new Venda();
        v.setCliente(clienteSelecionado);
        v.setDataVenda(new Date());
        v.setValorTotal(valorTotal);

        int idVenda = vendaDAO.inserir(v);

        if (idVenda == -1) {
            System.out.println("Erro ao registrar venda.");
            return false;
        }

        // Registrando cada item da venda
        v.setIdVenda(idVenda);

        for (ItensVenda item : itensTemporarios) {
            item.setVenda(v);
            itensVendaDAO.inserirItem(item); // Atualiza o estoque automaticamente
        }

        // Limpar lista temporária
        itensTemporarios.clear();
        valorTotal = 0;

        return true;
    }

//listar no histórico
    public List<Venda> listarVendas() {
        return vendaDAO.listar();
    }

*/
}
