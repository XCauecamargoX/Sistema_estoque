package rocket.View.Excluir;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class ExcluirProdutoApplication{
    public void abrirTela() throws IOException {
        FXMLLoader carregarMenu = new FXMLLoader(ExcluirProdutoApplication.class.getResource("/rocket/ExcluirProduto.fxml"));
        Scene scene = new Scene(carregarMenu.load(), 858, 700);
        Stage stage = new Stage();
        stage.setTitle("Exclusão de produto");
        stage.setScene(scene);
        stage.show();
    }
}
