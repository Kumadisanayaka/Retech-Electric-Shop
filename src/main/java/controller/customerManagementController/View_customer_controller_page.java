package controller.customerManagementController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.CustomerDTO;
import scene.SceneManager;

public class View_customer_controller_page {

    @FXML
    private TextArea addressAreaId;

    @FXML
    private Button backButton;

    @FXML
    private TextField customerCodeField;

    @FXML
    private TextField emailField;

    @FXML
    private TextField firstNameField;

    @FXML
    private TextField lastNameField;

    @FXML
    private TextField phoneField;

    @FXML
    void backButtonOnAction(ActionEvent event) {

        Stage stage = (Stage) backButton.getScene().getWindow();
        stage.close();

        SceneManager.switchPage("/view/customer_management_page.fxml");
    }

    public void setCustomer(CustomerDTO dto) {

        customerCodeField.setText(dto.getCode());
        firstNameField.setText(dto.getFirstName());
        lastNameField.setText(dto.getLastName());
        phoneField.setText(dto.getPhone());
        emailField.setText(dto.getEmail());
        addressAreaId.setText(dto.getAddress());
    }
}
