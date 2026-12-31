package rocket.View.Atualizar;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class AtualizarProdutoApplication{
    public void abrirTela() throws IOException {
        FXMLLoader carregarMenu = new FXMLLoader(AtualizarProdutoApplication.class.getResource("/rocket/AtualizarProduto.fxml"));
        Scene scene = new Scene(carregarMenu.load(), 950, 850);
        Stage stage = new Stage();
        stage.setTitle("Atualização de produto");
        stage.setScene(scene);
        stage.show();
    }
}