package rocket.View.Menu;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class MenuApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader carregarMenu = new FXMLLoader(MenuApplication.class.getResource("/rocket/Menu.fxml"));
        Scene scene = new Scene(carregarMenu.load(), 1024, 768);
        stage.setTitle("Menu");
        stage.setScene(scene);
        stage.show();
    }
}
