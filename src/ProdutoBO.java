package bo;

import dao.ProdutoDAO;
import model.Produto;

public class ProdutoBO {

    private ProdutoDAO dao;

    public ProdutoBO(ProdutoDAO dao) {
        this.dao = dao;
    }

    public void cadastrar(Produto produto) {
        // REGRA 1: Nome obrigatório
        if (produto.getNome() == null || produto.getNome().isEmpty())
            throw new IllegalArgumentException("Nome é obrigatório.");

        // REGRA 2: Preço não negativo
        if (produto.getPreco() < 0)
            throw new IllegalArgumentException("Preço não pode ser negativo.");

        // REGRA 3: Sem duplicatas
        if (!dao.buscarPorNome(produto.getNome()).isEmpty())
            throw new IllegalArgumentException("Produto já cadastrado.");

        // 4: Então persiste
        dao.salvar(produto);
    }
}
