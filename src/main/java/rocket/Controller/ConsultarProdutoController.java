package rocket.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.TableView;

public class ConsultarProdutoController {

    @FXML private TableView<Object> tabelaDeProdutos;

    @FXML
    public void initialize() {

        tabelaDeProdutos.setEditable(false);

        tabelaDeProdutos.setSortPolicy(table -> false);

        tabelaDeProdutos.getColumns().forEach(colunas -> {

            colunas.setResizable(false);
            colunas.setReorderable(false);
            colunas.setSortable(false);

        });
    }

}
