package model;

import java.util.ArrayList;

public class Pedido {
    private Cliente cliente;
    private ArrayList<ItemPedido> itens;
    private String status;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.itens = new ArrayList<ItemPedido>();
        this.status = "Aberto";
    }

    public void adicionarItem(Produto produto, int quantidade) {
        ItemPedido item = new ItemPedido(produto, quantidade);
        itens.add(item);
    }

    public double calcularTotal() {
        double total = 0;

        for (ItemPedido item : itens) {
            total = total + item.calcularSubtotal();
        }

        return total;
    }

    public void alterarStatus(String status) {
        this.status = status;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public ArrayList<ItemPedido> getItens() {
        return itens;
    }

    public String getStatus() {
        return status;
    }

    public String toString() {
        String texto = cliente.toString() + "\n";
        texto = texto + "Status: " + status + "\n";
        texto = texto + "Itens:\n";

        if (itens.isEmpty()) {
            texto = texto + "Nenhum item adicionado.\n";
        } else {
            for (ItemPedido item : itens) {
                texto = texto + item.toString() + "\n";
            }
        }

        texto = texto + "Total: R$ " + String.format("%.2f", calcularTotal());
        return texto;
    }
}
