
import dao.ProdutoDAO;
import dao.impl.ProdutoDAOImpl;
import bo.ProdutoBO;
import view.ProdutoView;
import controller.ProdutoController;
public class MAIN {

    public static void main(String[] args) {
        // 1. Camada DAO — acesso a dados
        ProdutoDAO dao = new ProdutoDAOImpl();

        // 2. Camada BO — regras de negócio (recebe DAO por injeção)
        ProdutoBO bo = new ProdutoBO(dao);

        // 3. Camada View — interface com o usuário
        ProdutoView view = new ProdutoView();

        // 4. Controller — maestro que conecta tudo
        ProdutoController controller = new ProdutoController(bo, view);

        // 5. Inicia a aplicação
        controller.iniciar();
    }
}
