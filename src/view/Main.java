package view;

import java.util.ArrayList;
import java.util.Scanner;
import controller.PedidoController;
import model.Pedido;
import model.Produto;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PedidoController controller = new PedidoController();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\nSISTEMA DE PEDIDOS - HAMBURGUERIA");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Criar pedido");
            System.out.println("4 - Adicionar produto ao pedido");
            System.out.println("5 - Listar pedidos");
            System.out.println("6 - Alterar status do pedido");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (Exception erro) {
                opcao = -1;
            }

            if (opcao == 1) {
                System.out.print("Nome do produto: ");
                String nome = scanner.nextLine();

                System.out.print("Preço do produto: ");
                double preco = Double.parseDouble(scanner.nextLine());

                controller.cadastrarProduto(nome, preco);
                System.out.println("Produto cadastrado com sucesso.");
            } else if (opcao == 2) {
                ArrayList<Produto> produtos = controller.listarProdutos();

                if (produtos.isEmpty()) {
                    System.out.println("Nenhum produto cadastrado.");
                } else {
                    System.out.println("\nPRODUTOS CADASTRADOS");

                    for (int i = 0; i < produtos.size(); i++) {
                        System.out.println((i + 1) + " - " + produtos.get(i));
                    }
                }
            } else if (opcao == 3) {
                System.out.print("Nome do cliente: ");
                String nomeCliente = scanner.nextLine();

                System.out.print("Telefone do cliente: ");
                String telefoneCliente = scanner.nextLine();

                Pedido pedido = controller.criarPedido(nomeCliente, telefoneCliente);
                System.out.println("Pedido criado com sucesso.");
                System.out.println(pedido);
            } else if (opcao == 4) {
                ArrayList<Pedido> pedidos = controller.listarPedidos();
                ArrayList<Produto> produtos = controller.listarProdutos();

                if (pedidos.isEmpty()) {
                    System.out.println("Nenhum pedido cadastrado.");
                } else if (produtos.isEmpty()) {
                    System.out.println("Nenhum produto cadastrado.");
                } else {
                    System.out.println("\nPEDIDOS");

                    for (int i = 0; i < pedidos.size(); i++) {
                        System.out.println((i + 1) + " - " + pedidos.get(i).getCliente().getNome() + " | Status: " + pedidos.get(i).getStatus());
                    }

                    System.out.print("Escolha o pedido: ");
                    int numeroPedido = Integer.parseInt(scanner.nextLine());

                    System.out.println("\nPRODUTOS");

                    for (int i = 0; i < produtos.size(); i++) {
                        System.out.println((i + 1) + " - " + produtos.get(i));
                    }

                    System.out.print("Escolha o produto: ");
                    int numeroProduto = Integer.parseInt(scanner.nextLine());

                    System.out.print("Quantidade: ");
                    int quantidade = Integer.parseInt(scanner.nextLine());

                    Pedido pedido = pedidos.get(numeroPedido - 1);
                    Produto produto = produtos.get(numeroProduto - 1);
                    controller.adicionarProdutoAoPedido(pedido, produto, quantidade);
                    System.out.println("Produto adicionado ao pedido.");
                }
            } else if (opcao == 5) {
                ArrayList<Pedido> pedidos = controller.listarPedidos();

                if (pedidos.isEmpty()) {
                    System.out.println("Nenhum pedido cadastrado.");
                } else {
                    System.out.println("\nPEDIDOS CADASTRADOS");

                    for (int i = 0; i < pedidos.size(); i++) {
                        System.out.println("\nPedido " + (i + 1));
                        System.out.println(pedidos.get(i));
                    }
                }
            } else if (opcao == 6) {
                ArrayList<Pedido> pedidos = controller.listarPedidos();

                if (pedidos.isEmpty()) {
                    System.out.println("Nenhum pedido cadastrado.");
                } else {
                    System.out.println("\nPEDIDOS");

                    for (int i = 0; i < pedidos.size(); i++) {
                        System.out.println((i + 1) + " - " + pedidos.get(i).getCliente().getNome() + " | Status: " + pedidos.get(i).getStatus());
                    }

                    System.out.print("Escolha o pedido: ");
                    int numeroPedido = Integer.parseInt(scanner.nextLine());

                    System.out.println("1 - Aberto");
                    System.out.println("2 - Em preparo");
                    System.out.println("3 - Pronto");
                    System.out.println("4 - Entregue");
                    System.out.println("5 - Cancelado");
                    System.out.print("Escolha o novo status: ");
                    int opcaoStatus = Integer.parseInt(scanner.nextLine());

                    String status = "Aberto";

                    if (opcaoStatus == 2) {
                        status = "Em preparo";
                    } else if (opcaoStatus == 3) {
                        status = "Pronto";
                    } else if (opcaoStatus == 4) {
                        status = "Entregue";
                    } else if (opcaoStatus == 5) {
                        status = "Cancelado";
                    }

                    Pedido pedido = pedidos.get(numeroPedido - 1);
                    controller.alterarStatusPedido(pedido, status);
                    System.out.println("Status alterado com sucesso.");
                }
            } else if (opcao == 0) {
                controller.salvarDados();
                System.out.println("Sistema encerrado.");
            } else {
                System.out.println("Opção inválida.");
            }
        }

        scanner.close();
    }
}
