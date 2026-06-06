package repository;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;
import model.Produto;

public class ProdutoRepository {
    private String caminhoArquivo;

    public ProdutoRepository(String caminhoArquivo) {
        this.caminhoArquivo = caminhoArquivo;
    }

    public void salvarProdutos(ArrayList<Produto> produtos) {
        try {
            File pasta = new File("data");
            pasta.mkdirs();

            PrintWriter escritor = new PrintWriter(new FileWriter(caminhoArquivo));

            for (Produto produto : produtos) {
                escritor.println(produto.getNome() + ";" + produto.getPreco());
            }

            escritor.close();
        } catch (Exception erro) {
            System.out.println("Erro ao salvar produtos.");
        }
    }

    public ArrayList<Produto> carregarProdutos() {
        ArrayList<Produto> produtos = new ArrayList<Produto>();

        try {
            File arquivo = new File(caminhoArquivo);

            if (!arquivo.exists()) {
                return produtos;
            }

            Scanner leitor = new Scanner(arquivo);

            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();
                String[] partes = linha.split(";");

                if (partes.length == 2) {
                    String nome = partes[0];
                    double preco = Double.parseDouble(partes[1]);
                    Produto produto = new Produto(nome, preco);
                    produtos.add(produto);
                }
            }

            leitor.close();
        } catch (Exception erro) {
            System.out.println("Erro ao carregar produtos.");
        }

        return produtos;
    }
}
