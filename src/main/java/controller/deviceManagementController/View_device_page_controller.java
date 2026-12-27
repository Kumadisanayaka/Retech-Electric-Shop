package controller.deviceManagementController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import model.DeviceDTO;
import scene.SceneManager;

public class View_device_page_controller {

    @FXML
    private Button backButton;

    @FXML
    private Button editDeviceButton;

    @FXML
    private Label lblBrand;

    @FXML
    private Label lblCustomerName;

    @FXML
    private Label lblDeviceCode;

    @FXML
    private Label lblDeviceName;

    @FXML
    private Label lblModel;

    @FXML
    private Label lblRegisteredDate;

    @FXML
    private Label lblSerialNumber;

    @FXML
    void backButtonOnAction(ActionEvent event) {

        Stage stage = (Stage) backButton.getScene().getWindow();
        stage.close();

        SceneManager.switchPage("/view/device_management_page.fxml");

    }

    public void setDevice(DeviceDTO dto) {

        lblDeviceCode.setText(dto.getDeviceCode());
        lblDeviceName.setText(dto.getDeviceName());
        lblCustomerName.setText(dto.getCustomerName());
        lblBrand.setText(dto.getBrand());
        lblModel.setText(dto.getModel());
        lblSerialNumber.setText(dto.getSerialNumber());
    }
}
