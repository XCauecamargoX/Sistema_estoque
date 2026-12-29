package rocket.View.Consultar;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class ConsultarProdutoApplication{
    public void abrirTela() throws IOException {
        FXMLLoader carregarMenu = new FXMLLoader(ConsultarProdutoApplication.class.getResource("/rocket/ConsultarProduto.fxml"));
        Scene scene = new Scene(carregarMenu.load(), 1280, 820);
        Stage stage = new Stage();
        stage.setTitle("Consulta de produto");
        stage.setScene(scene);
        stage.show();
    }
}
