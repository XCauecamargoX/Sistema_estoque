package rocket.Controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class ExcluirProdutoController {

    @FXML
    private AnchorPane painelPrincipal;
    @FXML
    private TextField idDoProdutoTxtF;

    @FXML
    public void initialize() {

        painelPrincipal.setFocusTraversable(true);

        Platform.runLater(() -> painelPrincipal.requestFocus());

        idDoProdutoTxtF.focusedProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {
                idDoProdutoTxtF.setPromptText("");
            }
            else if (!newValue && idDoProdutoTxtF.getText().isEmpty()){
                idDoProdutoTxtF.setPromptText("Código");
            }
        });
        painelPrincipal.setOnMouseClicked(e -> painelPrincipal.requestFocus());
    }
}
