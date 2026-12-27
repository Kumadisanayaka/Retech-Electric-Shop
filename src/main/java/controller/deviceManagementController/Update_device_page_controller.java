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

public class Update_device_page_controller implements Initializable {

    private final DeviceService service = new DeviceServiceImpl();

    @FXML
    private Button cancelButton;

    @FXML
    private ComboBox<String> cmbCustomer;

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
    private Button updateDeviceButton;

    @FXML
    void cancelButtonOnAction(ActionEvent event) {
        SceneManager.switchPage("/view/device_management_page.fxml");
    }


    @FXML
    void updateDeviceButtonOnAction(ActionEvent event) {
        String customerCode = cmbCustomer.getValue();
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

        Boolean isUpdated = service.updateDevice(dto);
        if (isUpdated) {

            showSuccess("Device updated successfully!");
            Stage stage = (Stage) updateDeviceButton.getScene().getWindow();
            stage.close();

            SceneManager.switchPage("/view/device_management_page.fxml");

        }else{

            showError("Device Update Faild!");
        }


    }

    private void loadCustomerCode(String customerCode) {

        ObservableList<String> codeList =
                FXCollections.observableArrayList(service.getCustomerCode());

        cmbCustomer.getItems().clear();
        cmbCustomer.getItems().addAll(codeList);
        cmbCustomer.setValue(customerCode);
    }

    public void setDevice(DeviceDTO dto) {

        txtDeviceCode.setText(dto.getDeviceCode());
        loadCustomerCode(dto.getCustomerCode());
        txtDeviceName.setText(dto.getDeviceName());
        txtBrand.setText(dto.getBrand());
        txtModel.setText(dto.getModel());
        txtSerialNumber.setText(dto.getSerialNumber());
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

    }
}
