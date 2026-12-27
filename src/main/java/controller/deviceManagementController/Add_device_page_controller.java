package controller.deviceManagementController;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.DeviceDTO;
import scene.SceneManager;
import service.DeviceService;
import service.impl.DeviceServiceImpl;
import util.FormValidator;

import java.net.URL;
import java.util.ResourceBundle;

public class Add_device_page_controller implements Initializable {

    private final DeviceService service = new DeviceServiceImpl();

    @FXML
    private Button cancelButton;

    @FXML
    private Button clearButton;

    @FXML
    private ComboBox<String> cmbCustomer;

    @FXML
    private Button saveDeviceButton;

    @FXML
    private TextField txtBrand;

    @FXML
    private TextField txtDeviceCode;

    @FXML
    private TextField txtDeviceName;

    @FXML
    private TextField txtModel;

    @FXML
    private TextField txtSerialNumber;

    @FXML
    void cancelButtonOnAction(ActionEvent event) {

        SceneManager.switchPage("/view/device_management_page.fxml");
    }

    @FXML
    void clearButtonOnAction(ActionEvent event) {

        cmbCustomer.getItems().clear();
        txtDeviceName.clear();
        txtBrand.clear();
        txtModel.clear();
        txtSerialNumber.clear();

    }

    @FXML
    void saveDeviceButtonOnAction(ActionEvent event) {

        String customerCode = cmbCustomer.getValue();
        if (customerCode == null) {
            showError("Please Select Customer Code!");
            return;
        }
        Integer customerId = service.getCustomerId(customerCode);

        String deviceCode = txtDeviceCode.getText();
        String deviceName = txtDeviceName.getText();
        String brand = txtBrand.getText();
        String model = txtModel.getText();
        String serialNo = txtSerialNumber.getText();

        if (!FormValidator.isValidName(deviceName)) {
            showError("Please Enter Correct Device Name.");
            return;
        }

        DeviceDTO dto = new DeviceDTO();
        dto.setDeviceCode(deviceCode);
        dto.setCustomerId(customerId);
        dto.setDeviceName(deviceName);
        if (brand != null) {
            dto.setBrand(brand);
        }
        if (model != null) {
            dto.setModel(model);
        }
        if (serialNo != null) {
            dto.setSerialNumber(serialNo);
        }

        Boolean isAdded = service.saveNewDevice(dto);
        if (isAdded) {

            showSuccess("Device Added successfully!");
            Stage stage = (Stage) saveDeviceButton.getScene().getWindow();
            stage.close();

            SceneManager.switchPage("/view/device_management_page.fxml");

        }else{

            showError("Device Add Faild!");
        }
    }

    private void loadDeviceCode(){
        String deviceCode = service.genarateDeviceCode();
        txtDeviceCode.setText(deviceCode);
    }

    private void loadCustomerCode(){
        ObservableList<String> customerCodeList =
                FXCollections.observableArrayList(service.getCustomerCode());

        cmbCustomer.getItems().clear();
        cmbCustomer.getItems().addAll(customerCodeList);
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
        loadDeviceCode();
        loadCustomerCode();
    }
}
