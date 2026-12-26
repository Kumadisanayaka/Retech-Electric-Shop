package controller.paymentManagementController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import scene.SceneManager;

public class Payment_management_page_controller {

    @FXML
    private TableColumn<?, ?> clmAction;

    @FXML
    private TableColumn<?, ?> clmAmount;

    @FXML
    private TableColumn<?, ?> clmCustomer;

    @FXML
    private TableColumn<?, ?> clmInvoiceCode;

    @FXML
    private TableColumn<?, ?> clmInvoiceType;

    @FXML
    private TableColumn<?, ?> clmPaymentCode;

    @FXML
    private TableColumn<?, ?> clmPaymentDate;

    @FXML
    private TableColumn<?, ?> clmPaymentMethod;

    @FXML
    private ComboBox<?> cmbPaymentMethods;

    @FXML
    private Button customersNavButton;

    @FXML
    private Button dashboardNavButton;

    @FXML
    private DatePicker datePickerPaymentDate;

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
    private Button recordPaymentButton;

    @FXML
    private Button repairsNavButton;

    @FXML
    private Button reportsNavButton;

    @FXML
    private Button sparePartsNavButton;

    @FXML
    private Button suppliersNavButton;

    @FXML
    private TableView<?> tblPaymentList;

    @FXML
    private TextField txtSearch;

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
    void recordPaymentButtonOnAction(ActionEvent event) {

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
