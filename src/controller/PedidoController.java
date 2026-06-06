package controller;

import java.util.ArrayList;
import model.Pedido;
import model.Produto;
import model.Cliente;
import repository.ProdutoRepository;
import repository.PedidoRepository;

public class PedidoController {
    private ArrayList<Produto> produtos;
    private ArrayList<Pedido> pedidos;
    private ProdutoRepository produtoRepository;
    private PedidoRepository pedidoRepository;

    public PedidoController() {
        produtoRepository = new ProdutoRepository("data/produtos.txt");
        pedidoRepository = new PedidoRepository("data/pedidos.txt");
        carregarDados();
    }

    public void cadastrarProduto(String nome, double preco) {
        Produto produto = new Produto(nome, preco);
        produtos.add(produto);
        salvarDados();
    }

    public ArrayList<Produto> listarProdutos() {
        return produtos;
    }

    public Pedido criarPedido(String nomeCliente, String telefoneCliente) {
        Cliente cliente = new Cliente(nomeCliente, telefoneCliente);
        Pedido pedido = new Pedido(cliente);
        pedidos.add(pedido);
        salvarDados();
        return pedido;
    }

    public void adicionarProdutoAoPedido(Pedido pedido, Produto produto, int quantidade) {
        pedido.adicionarItem(produto, quantidade);
        salvarDados();
    }

    public void alterarStatusPedido(Pedido pedido, String status) {
        pedido.alterarStatus(status);
        salvarDados();
    }

    public ArrayList<Pedido> listarPedidos() {
        return pedidos;
    }

    public void salvarDados() {
        produtoRepository.salvarProdutos(produtos);
        pedidoRepository.salvarPedidos(pedidos);
    }

    public void carregarDados() {
        produtos = produtoRepository.carregarProdutos();
        pedidos = pedidoRepository.carregarPedidos();
    }
}
