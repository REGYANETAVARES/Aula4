package view;

import model.Produto;
import java.util.Scanner;

public class ProdutoView {

    private Scanner scanner = new Scanner(System.in);

    public Produto lerDadosProduto() {
        System.out.println("\n=== Cadastrar Produto ===");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Preço: ");
        double preco = Double.parseDouble(scanner.nextLine());

        System.out.print("Estoque: ");
        int estoque = Integer.parseInt(scanner.nextLine());

        return new Produto(0, nome, preco, estoque);
    }

    public int lerOpcao() {
        System.out.print("Escolha uma opção: ");
        return Integer.parseInt(scanner.nextLine());
    }

    public void exibirMenu() {
        System.out.println("\n========= MENU =========");
        System.out.println("1 - Cadastrar Produto");
        System.out.println("0 - Sair");
        System.out.println("========================");
    }

    public void exibirMensagemSucesso(String mensagem) {
        System.out.println("✔ SUCESSO: " + mensagem);
    }

    public void exibirMensagemErro(String mensagem) {
        System.out.println("✘ ERRO: " + mensagem);
    }
}
