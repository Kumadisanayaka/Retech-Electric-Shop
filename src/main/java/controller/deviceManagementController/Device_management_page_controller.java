package controller.deviceManagementController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import scene.SceneManager;

public class Device_management_page_controller {

    @FXML
    private Button addDeviceButton;

    @FXML
    private TableColumn<?, ?> clmAction;

    @FXML
    private TableColumn<?, ?> clmBrand;

    @FXML
    private TableColumn<?, ?> clmCustomer;

    @FXML
    private TableColumn<?, ?> clmDeviceCode;

    @FXML
    private TableColumn<?, ?> clmDeviceName;

    @FXML
    private TableColumn<?, ?> clmModel;

    @FXML
    private TableColumn<?, ?> clmRegisteredDate;

    @FXML
    private TableColumn<?, ?> clmSerialNumber;

    @FXML
    private ComboBox<?> cmbCustomers;

    @FXML
    private Button customersNavButton;

    @FXML
    private Button dashboardNavButton;

    @FXML
    private Button devicesNavButton;

    @FXML
    private Button employeesNavButton;

    @FXML
    private Button invoicesNavButton;

    @FXML
    private Label lblUserName;

    @FXML
    private Label lblUserRole;

    @FXML
    private Button logoutButton;

    @FXML
    private Button paymentsNavButton;

    @FXML
    private Button purchasesNavButton;

    @FXML
    private Button repairsNavButton;

    @FXML
    private Button reportsNavButton;

    @FXML
    private Button sparePartsNavButton;

    @FXML
    private Button suppliersNavButton;

    @FXML
    private TableView<?> tblDeviceList;

    @FXML
    private TextField txtSearch;

    @FXML
    void addDeviceButtonOnAction(ActionEvent event) {

    }

    @FXML
    void customersNavButtonOnAction(ActionEvent event) {

    }

    @FXML
    void dashboardNavButtonOnAction(ActionEvent event) {

        SceneManager.switchPage("/view/main_dashboard_page.fxml");

    }

    @FXML
    void devicesNavButtonOnAction(ActionEvent event) {

    }

    @FXML
    void employeesNavButtonOnAction(ActionEvent event) {

    }

    @FXML
    void invoicesNavButtonOnAction(ActionEvent event) {

    }

    @FXML
    void logoutButtonOnAction(ActionEvent event) {

    }

    @FXML
    void paymentsNavButtonOnAction(ActionEvent event) {

    }

    @FXML
    void purchasesNavButtonOnAction(ActionEvent event) {

    }

    @FXML
    void repairsNavButtonOnAction(ActionEvent event) {

    }

    @FXML
    void reportsNavButtonOnAction(ActionEvent event) {

    }

    @FXML
    void sparePartsNavButtonOnAction(ActionEvent event) {

    }

    @FXML
    void suppliersNavButtonOnAction(ActionEvent event) {

    }

}
