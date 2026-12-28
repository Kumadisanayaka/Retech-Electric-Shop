package controller.repairManagemntController;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import model.RepairEstimateDTO;
import scene.SceneManager;
import service.RepairService;
import service.impl.RepairServiceImpl;

import java.net.URL;
import java.util.ResourceBundle;

public class Repair_management_page_controller implements Initializable {

    private final RepairService service = new RepairServiceImpl();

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
    private ComboBox<String> cmbFilterStatusEstimate;

    @FXML
    private ComboBox<?> cmbFilterStatusJobs;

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
    private TableView<RepairEstimateDTO> estimateTable;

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

    private void loadTotalEstimateCardData(){
        Integer totalEstimate = service.getTotalEstimateCount();
        lblTotalEstimatesValue.setText(String.valueOf(totalEstimate));
    }

    private void loadTotalRepairJobCardValue(){
        Integer totalRepairJobs = service.getTotalRepairJobsCount();
        lblTotalJobsValue.setText(String.valueOf(totalRepairJobs));
    }

    private void loadTotalInProgressJobsCardValue(){
        Integer totalInprogressJobs = service.getTotalInprogressJobsCount();
        lblInProgressValue.setText(String.valueOf(totalInprogressJobs));
    }

    private void loadTotalCompletedJobsCardValue(){
        Integer totalCompletedJobs = service.getTotalCompletedJobsCount();
        lblCompletedValue.setText(String.valueOf(totalCompletedJobs));
    }

    private void loadRepairEstimateStatusFilterData(){
        cmbFilterStatusEstimate.getItems().addAll(
                "ALL",
                "PENDING",
                "ACCEPTED",
                "REJECTED"
        );
        cmbFilterStatusEstimate.setValue("ALL");
    }

    private void loadRepairEstimateTableData(){
        String searchText = estimateSearchField.getText();
        String status = cmbFilterStatusEstimate.getValue();

        ObservableList<RepairEstimateDTO> repairEstimateDTOS =
                FXCollections.observableArrayList(service.getRepairEstimateTableData(searchText,status));

        estimateTable.setItems(repairEstimateDTOS);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadTotalEstimateCardData();
        loadTotalRepairJobCardValue();
        loadTotalInProgressJobsCardValue();
        loadTotalCompletedJobsCardValue();
        loadRepairEstimateStatusFilterData();
    }
}
