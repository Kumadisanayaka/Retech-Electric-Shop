package controller.repairManagemntController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import scene.SceneManager;

public class Repair_management_page_controller {

    @FXML
    private Button IdAddEstimateButton;

    @FXML
    private Tab IdEstimateTab;

    @FXML
    private Tab IdJobsTab;

    @FXML
    private TabPane IdRepairTabPane;

    @FXML
    private TextField JobSearchField;

    @FXML
    private TableColumn<?, ?> clmActions;

    @FXML
    private TableColumn<?, ?> clmActualCompletion;

    @FXML
    private TableColumn<?, ?> clmCustomer;

    @FXML
    private TableColumn<?, ?> clmDevice;

    @FXML
    private TableColumn<?, ?> clmEstimateCode;

    @FXML
    private TableColumn<?, ?> clmEstimateDate;

    @FXML
    private TableColumn<?, ?> clmEstimatedAmount;

    @FXML
    private TableColumn<?, ?> clmExpectedCompletion;

    @FXML
    private TableColumn<?, ?> clmJobCode;

    @FXML
    private TableColumn<?, ?> clmStartDate;

    @FXML
    private TableColumn<?, ?> clmStatus;

    @FXML
    private TableColumn<?, ?> clmTechnician;

    @FXML
    private ComboBox<?> cmbFilterStatus;

    @FXML
    private Button customersNavButton;

    @FXML
    private Button dashboardNavButton;

    @FXML
    private Button devicesNavButton;

    @FXML
    private Button employeesNavButton;

    @FXML
    private TextField estimateSearchField;

    @FXML
    private TableView<?> estimateTable;

    @FXML
    private Button invoicesNavButton;

    @FXML
    private Label lblCompletedValue;

    @FXML
    private Label lblInProgressValue;

    @FXML
    private Label lblTotalEstimatesValue;

    @FXML
    private Label lblTotalJobsValue;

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
