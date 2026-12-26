package controller.customerManagementController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import scene.SceneManager;

import java.net.URL;
import java.util.ResourceBundle;

public class Customer_management_page_controller implements Initializable {

    @FXML
    private Button addCustomerButton;

    @FXML
    private TableColumn<?, ?> clmAction;

    @FXML
    private TableColumn<?, ?> clmAddress;

    @FXML
    private TableColumn<?, ?> clmCustomerCode;

    @FXML
    private TableColumn<?, ?> clmEmail;

    @FXML
    private TableColumn<?, ?> clmFullName;

    @FXML
    private TableColumn<?, ?> clmPhoneNumber;

    @FXML
    private TextField customerSearchField;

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
    private TableView<?> tblCustomer;

    @FXML
    void addCustomerButtonOnAction(ActionEvent event) {

    }

    @FXML
    void customersNavButtonOnAction(ActionEvent event) {

        SceneManager.switchPage("/view/customer_management_page.fxml");

    }

    @FXML
    void dashboardNavButtonOnAction(ActionEvent event) {

        SceneManager.switchPage("/view/main_dashboard_page.fxml");
    }

    @FXML
    void devicesNavButtonOnAction(ActionEvent event) {

        SceneManager.switchPage("/view/device_management_page.fxml");

    }

    @FXML
    void employeesNavButtonOnAction(ActionEvent event) {
        SceneManager.switchPage("/view/employee_management_page.fxml");
    }

    @FXML
    void invoicesNavButtonOnAction(ActionEvent event) {
        SceneManager.switchPage("/view/invoice_management_page.fxml");
    }

    @FXML
    void logoutButtonOnAction(ActionEvent event) {

    }

    @FXML
    void paymentsNavButtonOnAction(ActionEvent event) {
        SceneManager.switchPage("/view/payment_management_page.fxml");
    }

    @FXML
    void purchasesNavButtonOnAction(ActionEvent event) {
        SceneManager.switchPage("/view/purchase_management_page.fxml");
    }

    @FXML
    void repairsNavButtonOnAction(ActionEvent event) {
        SceneManager.switchPage("/view/repair_management_page.fxml");
    }

    @FXML
    void reportsNavButtonOnAction(ActionEvent event) {
        SceneManager.switchPage("/view/report_management_page.fxml");
    }

    @FXML
    void sparePartsNavButtonOnAction(ActionEvent event) {
        SceneManager.switchPage("/view/spare_parts_management_page.fxml");
    }

    @FXML
    void suppliersNavButtonOnAction(ActionEvent event) {
        SceneManager.switchPage("/view/supplier_management_page.fxml");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}
