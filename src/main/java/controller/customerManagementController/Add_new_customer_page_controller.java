package controller.customerManagementController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.CustomerDTO;
import scene.SceneManager;
import service.Customerservice;
import service.impl.CustomerServiceImpl;
import util.FormValidator;

import java.net.URL;
import java.util.ResourceBundle;

public class Add_new_customer_page_controller implements Initializable {

    private final Customerservice service = new CustomerServiceImpl();

    @FXML
    private TextArea addressAreaId;

    @FXML
    private Button backButton;

    @FXML
    private Button cancelButton;

    @FXML
    private Button clearButton;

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
    private Button saveCustomerButton;

    @FXML
    void backButtonOnAction(ActionEvent event) {
        SceneManager.switchPage("/view/customer_management_page.fxml");
    }

    @FXML
    void cancelButtonOnAction(ActionEvent event) {
        SceneManager.switchPage("/view/customer_management_page.fxml");
    }

    @FXML
    void clearButtonOnAction(ActionEvent event) {

        firstNameField.clear();
        lastNameField.clear();
        phoneField.clear();
        emailField.clear();
        addressAreaId.clear();
    }

    @FXML
    void saveCustomerButtonOnAction(ActionEvent event) {
        String code = customerCodeField.getText();
        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();
        String phone = phoneField.getText();
        String email = emailField.getText();
        String address = addressAreaId.getText();

        if(!FormValidator.isValidName(firstName)){
            showError("Please enter a valid name.");
            return;
        }

        if (!FormValidator.isValidName(lastName)) {
            showError("Please enter a valid name.");
            return;
        }

        if (!FormValidator.isValidPhone(phone)) {
            showError("Please enter a valid phone number.");
            return;
        }

        if (!FormValidator.isValidEmail(email)) {
            showError("Please enter a valid email address.");
            return;
        }

        if (!FormValidator.isValidAddress(address)) {
            showError("Please enter a address correctly.");
            return;
        }

        CustomerDTO dto = new CustomerDTO();
        dto.setCode(code);
        dto.setFirstName(firstName);
        dto.setLastName(lastName);
        dto.setPhone(phone);
        dto.setEmail(email);
        dto.setAddress(address);

        Boolean isAdded = service.saveNewCustomer(dto);

        if (isAdded) {

            showSuccess("Customer Added successfully!");
            SceneManager.switchPage("/view/customer_management_page.fxml");
            Stage stage = (Stage) saveCustomerButton.getScene().getWindow();
            stage.close();

        }else{

            showError("Customer Add Faild!");
        }
    }

    private void loadCustomerCode(){
        String newCustomerCode = service.genarateCustomerCode();
        customerCodeField.setText(newCustomerCode);
    }

    private void showError(String message){

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Error");
        alert.setHeaderText("Invalid Input!");
        alert.setContentText(message);

        alert.showAndWait();

    }

    private void showSuccess(String message){

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Success");
        alert.setHeaderText("Operation Successful");
        alert.setContentText(message);

        alert.showAndWait();

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadCustomerCode();
    }
}
