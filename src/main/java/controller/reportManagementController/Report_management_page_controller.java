package controller.reportManagementController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import scene.SceneManager;

public class Report_management_page_controller {

    @FXML
    private Button clearFiltersButton;

    @FXML
    private ComboBox<?> cmbReportCategory;

    @FXML
    private ComboBox<?> cmbReportType;

    @FXML
    private Button customersNavButton;

    @FXML
    private Button dashboardNavButton;

    @FXML
    private DatePicker datePickerEndDate;

    @FXML
    private DatePicker datePickerStartDate;

    @FXML
    private Button devicesNavButton;

    @FXML
    private Button employeesNavButton;

    @FXML
    private Button genarateReportButton;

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
    private TableView<?> tblReportResult;

    @FXML
    void clearFiltersButtonOnAction(ActionEvent event) {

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
    void genarateReportButtonOnAction(ActionEvent event) {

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
