package rocket.Controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

import java.util.ArrayList;

public class CadastrarProdutoController {
    @FXML
    private TextField idDoProduto;
    @FXML
    private AnchorPane painelDoFundo;
    @FXML
    private Button cadastrarProdutoBtn;
    @FXML
    private TextField idDoProdutoTxtF;
    @FXML
    private TextField quantidadeDoProdutoTxtF;
    @FXML
    private TextField valorDoProdutoTxtF;
    @FXML
    private TextField nomeDoProdutoTxtF;
    @FXML
    private TextField tipoDoProdutoTxtF;


    @FXML
    public void initialize() {

        painelDoFundo.setFocusTraversable(true);

        Platform.runLater(() -> painelDoFundo.requestFocus());

        idDoProduto.focusedProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {
                idDoProduto.setPromptText("");
            } else if (!newValue && idDoProduto.getText().isEmpty()) {
                idDoProduto.setPromptText("Código");
            }
        });

        painelDoFundo.setOnMouseClicked(e -> painelDoFundo.requestFocus());
    }


    private ArrayList<TextField> camposDoCadastro = new ArrayList<>();
    public void conferirCampos(){
        cadastrarProdutoBtn.setOnAction(actionEvent -> {
            for(TextField i : camposDoCadastro){

                if(i.getCharacters().equals(null)){

                }

            }
        });
    }
}

