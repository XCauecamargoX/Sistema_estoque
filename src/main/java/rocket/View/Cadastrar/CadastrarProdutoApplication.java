package rocket.View.Cadastrar;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class CadastrarProdutoApplication{

    public void abrirTela() throws IOException {
        FXMLLoader carregarMenu = new FXMLLoader(CadastrarProdutoApplication.class.getResource("/rocket/CadastrarProduto.fxml"));
        Scene scene = new Scene(carregarMenu.load(), 950, 700);
        Stage stage = new Stage();
        stage.setTitle("Cadastro de produto");
        stage.setScene(scene);
        stage.show();
    }
}
