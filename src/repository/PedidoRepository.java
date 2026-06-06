package repository;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;
import model.Cliente;
import model.ItemPedido;
import model.Pedido;
import model.Produto;

public class PedidoRepository {
    private String caminhoArquivo;

    public PedidoRepository(String caminhoArquivo) {
        this.caminhoArquivo = caminhoArquivo;
    }

    public void salvarPedidos(ArrayList<Pedido> pedidos) {
        try {
            File pasta = new File("data");
            pasta.mkdirs();

            PrintWriter escritor = new PrintWriter(new FileWriter(caminhoArquivo));

            for (Pedido pedido : pedidos) {
                String linha = pedido.getCliente().getNome() + ";";
                linha = linha + pedido.getCliente().getTelefone() + ";";
                linha = linha + pedido.getStatus() + ";";

                ArrayList<ItemPedido> itens = pedido.getItens();

                for (int i = 0; i < itens.size(); i++) {
                    ItemPedido item = itens.get(i);
                    linha = linha + item.getProduto().getNome() + ",";
                    linha = linha + item.getProduto().getPreco() + ",";
                    linha = linha + item.getQuantidade();

                    if (i < itens.size() - 1) {
                        linha = linha + "|";
                    }
                }

                escritor.println(linha);
            }

            escritor.close();
        } catch (Exception erro) {
            System.out.println("Erro ao salvar pedidos.");
        }
    }

    public ArrayList<Pedido> carregarPedidos() {
        ArrayList<Pedido> pedidos = new ArrayList<Pedido>();

        try {
            File arquivo = new File(caminhoArquivo);

            if (!arquivo.exists()) {
                return pedidos;
            }

            Scanner leitor = new Scanner(arquivo);

            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();
                String[] partes = linha.split(";", 4);

                if (partes.length == 4) {
                    Cliente cliente = new Cliente(partes[0], partes[1]);
                    Pedido pedido = new Pedido(cliente);
                    pedido.alterarStatus(partes[2]);

                    if (!partes[3].isEmpty()) {
                        String[] itens = partes[3].split("\\|");

                        for (String textoItem : itens) {
                            String[] dadosItem = textoItem.split(",");

                            if (dadosItem.length == 3) {
                                String nomeProduto = dadosItem[0];
                                double precoProduto = Double.parseDouble(dadosItem[1]);
                                int quantidade = Integer.parseInt(dadosItem[2]);
                                Produto produto = new Produto(nomeProduto, precoProduto);
                                pedido.adicionarItem(produto, quantidade);
                            }
                        }
                    }

                    pedidos.add(pedido);
                }
            }

            leitor.close();
        } catch (Exception erro) {
            System.out.println("Erro ao carregar pedidos.");
        }

        return pedidos;
    }
}
