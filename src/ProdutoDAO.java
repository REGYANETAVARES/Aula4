package dao;

import model.Produto;
import java.util.List;

public interface ProdutoDAO {
    void salvar(Produto produto);           // CREATE
    Produto buscarPorId(int id);            // READ
    List<Produto> listarTodos();            // READ ALL
    void atualizar(Produto produto);        // UPDATE
    void deletar(int id);                   // DELETE
    List<Produto> buscarPorNome(String nome); // SEARCH
}
