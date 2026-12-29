package rocket.Controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class CadastrarProdutoController {
    @FXML
    private TextField idDoProduto;
    @FXML
    private AnchorPane painelDoFundo;

    @FXML
    public void initialize() {

        painelDoFundo.setFocusTraversable(true);

        Platform.runLater(() -> painelDoFundo.requestFocus());

        idDoProduto.focusedProperty().addListener((observable, oldValue, newValue) -> {
                if (newValue) {
                    idDoProduto.setPromptText("");
                }
                else if (!newValue && idDoProduto.getText().isEmpty()){
                    idDoProduto.setPromptText("Código");
                }
            });

        painelDoFundo.setOnMouseClicked(e -> painelDoFundo.requestFocus());
    }
}
