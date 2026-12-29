module rocket.view {

    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    requires org.kordamp.ikonli.javafx;
    opens rocket to javafx.fxml;
    exports rocket.View.Atualizar;
    opens rocket.View.Atualizar to javafx.fxml;

    exports rocket.View.Excluir;
    opens rocket.View.Excluir to javafx.fxml;

    exports rocket.View.Menu;
    opens rocket.View.Menu to javafx.fxml;
    exports rocket.View.Cadastrar;
    opens rocket.View.Cadastrar to javafx.fxml;
    exports rocket.View.Consultar;
    opens rocket.View.Consultar to javafx.fxml;
    exports rocket.Controller;
    opens rocket.Controller to javafx.fxml;
}