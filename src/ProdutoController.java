package controller;

import bo.ProdutoBO;
import model.Produto;
import view.ProdutoView;

public class ProdutoController {

    private ProdutoBO bo;
    private ProdutoView view;

    public ProdutoController(ProdutoBO bo, ProdutoView view) {
        this.bo = bo;
        this.view = view;
    }

    public void iniciar() {
        int opcao = -1;
        while (opcao != 0) {
            view.exibirMenu();
            opcao = view.lerOpcao();

            switch (opcao) {
                case 1:
                    cadastrarProduto();
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    view.exibirMensagemErro("Opção inválida.");
            }
        }
    }

    private void cadastrarProduto() {
        try {
            Produto produto = view.lerDadosProduto();   // 1. Lê da View
            bo.cadastrar(produto);                       // 2. Aciona o BO
            view.exibirMensagemSucesso("Cadastrado!");  // 3. Retorna à View
        } catch (Exception e) {
            view.exibirMensagemErro(e.getMessage());    // 4. Mostra erro
        }
    }
}
