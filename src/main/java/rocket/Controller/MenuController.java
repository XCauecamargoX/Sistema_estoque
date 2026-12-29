package rocket.Controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.SplitPane;
import rocket.View.Atualizar.AtualizarProdutoApplication;
import rocket.View.Cadastrar.CadastrarProdutoApplication;
import rocket.View.Consultar.ConsultarProdutoApplication;
import rocket.View.Excluir.ExcluirProdutoApplication;

import java.io.IOException;

public class MenuController {
    @FXML private SplitPane divisorMenu;
    @FXML private Button cadastrarProdutoBtn;
    @FXML private Button visualizarProdutoBtn;
    @FXML private Button atualizarProdutoBtn;
    @FXML private Button excluirProdutoBtn;
    CadastrarProdutoApplication telaCadastrar = new CadastrarProdutoApplication();
    ConsultarProdutoApplication telaConsultar = new ConsultarProdutoApplication();
    AtualizarProdutoApplication telaAtualizar = new AtualizarProdutoApplication();
    ExcluirProdutoApplication telaExcluir = new ExcluirProdutoApplication();
    public MenuController(){
    }

    @FXML
    public void initialize() {

        Platform.runLater(() -> {


            divisorMenu.lookupAll(".split-pane-divider").forEach(divider ->
            {
                divider.setMouseTransparent(true);
                divider.setStyle("-fx-background-color:  #FADD00;");
            });
        });

        opcaoDoMenu();
    }

    @FXML
    public void opcaoDoMenu(){
        cadastrarProdutoBtn.setOnAction(actionEvent ->{
            try{
                telaCadastrar.abrirTela();
            }catch(IOException e){
                e.printStackTrace();
            }
        });

        visualizarProdutoBtn.setOnAction(actionEvent ->{
            try{
                telaConsultar.abrirTela();
            }catch(IOException e){
                e.printStackTrace();
            }
        });

        atualizarProdutoBtn.setOnAction(actionEvent ->{
            try{
                telaAtualizar.abrirTela();
            }catch(IOException e){
                e.printStackTrace();
            }
        });

        excluirProdutoBtn.setOnAction(actionEvent ->{
            try{
                telaExcluir.abrirTela();
            }catch(IOException e){
                e.printStackTrace();
            }
        });
    }
}
