package controller.loginController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import scene.SceneManager;
import service.LoginService;
import service.impl.LoginServiceImpl;

public class Login_page_controller {
    
    private final LoginService service = new LoginServiceImpl();

    @FXML
    private Button btnClear;

    @FXML
    private Button btnLogin;

    @FXML
    private Label lblError;

    @FXML
    private TextField txtPassword;

    @FXML
    private TextField txtUsername;

    @FXML
    void btnClearOnAction(ActionEvent event) {

    }

    @FXML
    void btnLoginOnAction(ActionEvent event) {

        if (service.checkUserNameAddPassword(txtUsername.getText(),txtPassword.getText())) {
            SceneManager.switchPage("view/main_dashboard_page.fxml");
        }else{
            lblError.setText("Invalid username or password.");
        }
    }

}
