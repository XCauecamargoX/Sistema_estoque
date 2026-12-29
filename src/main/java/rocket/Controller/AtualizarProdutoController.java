package rocket.Controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class AtualizarProdutoController{
    @FXML
    private AnchorPane painelPrincipal;
    @FXML
    private ChoiceBox produtoParaAlterarChoiceB;
    @FXML
    private TextField idDoProdutoTxtF;
    @FXML
    private TextField nomeDoProdutoTxtF;
    @FXML
    private TextField quantiaDoProdutoTxtF;
    @FXML
    private ChoiceBox tipoDoProdutoChoiceB;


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

        nomeDoProdutoTxtF.focusedProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {
                nomeDoProdutoTxtF.setPromptText("");
            }
            else if (!newValue && nomeDoProdutoTxtF.getText().isEmpty()){
                nomeDoProdutoTxtF.setPromptText("Nome");
            }
        });

        quantiaDoProdutoTxtF.focusedProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {
                quantiaDoProdutoTxtF.setPromptText("");
            }
            else if (!newValue && quantiaDoProdutoTxtF.getText().isEmpty()){
                quantiaDoProdutoTxtF.setPromptText("Quantia");
            }
        });
        painelPrincipal.setOnMouseClicked(e -> painelPrincipal.requestFocus());
    }
}
