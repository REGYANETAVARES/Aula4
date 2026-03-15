package dao.impl;

import dao.ProdutoDAO;
import model.Produto;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAOImpl implements ProdutoDAO {

    private List<Produto> banco = new ArrayList<>();
    private int proximoId = 1;

    @Override
    public void salvar(Produto produto) {
        produto.setId(proximoId++);
        banco.add(produto);
    }

    @Override
    public Produto buscarPorId(int id) {
        for (Produto p : banco) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    @Override
    public List<Produto> listarTodos() {
        return new ArrayList<>(banco);
    }

    @Override
    public void atualizar(Produto produto) {
        for (int i = 0; i < banco.size(); i++) {
            if (banco.get(i).getId() == produto.getId()) {
                banco.set(i, produto);
                return;
            }
        }
    }

    @Override
    public void deletar(int id) {
        banco.removeIf(p -> p.getId() == id);
    }

    @Override
    public List<Produto> buscarPorNome(String nome) {
        List<Produto> resultado = new ArrayList<>();
        for (Produto p : banco) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                resultado.add(p);
            }
        }
        return resultado;
    }
}
