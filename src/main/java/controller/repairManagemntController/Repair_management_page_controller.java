package controller.repairManagemntController;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import model.RepairEstimateDTO;
import model.RepairEstimateItemDTO;
import scene.SceneManager;
import service.RepairService;
import service.impl.RepairServiceImpl;

import java.io.IOException;
import java.net.URL;
import java.util.List;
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
    private TableColumn<RepairEstimateDTO, Void> clmActionsRE;

    @FXML
    private TableColumn<?, ?> clmActionsRJ;

    @FXML
    private TableColumn<?, ?> clmActualCompletionRJ;

    @FXML
    private TableColumn<RepairEstimateDTO, String> clmCustomerRE;

    @FXML
    private TableColumn<?, ?> clmCustomerRJ;

    @FXML
    private TableColumn<RepairEstimateDTO, String> clmDeviceRE;

    @FXML
    private TableColumn<?, ?> clmDeviceRJ;

    @FXML
    private TableColumn<RepairEstimateDTO, String> clmEstimateCodeRE;

    @FXML
    private TableColumn<?, ?> clmEstimateCodeRJ;

    @FXML
    private TableColumn<RepairEstimateDTO, String> clmEstimateDateRE;

    @FXML
    private TableColumn<RepairEstimateDTO, String> clmEstimatedAmountRE;

    @FXML
    private TableColumn<RepairEstimateDTO, String> clmExpectedCompletionRE;

    @FXML
    private TableColumn<?, ?> clmExpectedCompletionRJ;

    @FXML
    private TableColumn<?, ?> clmJobCode;

    @FXML
    private TableColumn<?, ?> clmStartDateRJ;

    @FXML
    private TableColumn<RepairEstimateDTO, String> clmStatusRE;

    @FXML
    private TableColumn<?, ?> clmStatusRJ;

    @FXML
    private TableColumn<?, ?> clmTechnicianRJ;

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
    private TableView<?> tblRepairJobs;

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

    private void openUpdateEstimatePage(RepairEstimateDTO estimateDTO, List<RepairEstimateItemDTO> itemDTOS) throws IOException {

        FXMLLoader loader =
                new FXMLLoader(getClass().getResource("/view/update_repair_estimate_page.fxml"));

        Parent root = loader.load();

        Update_repair_estimate_page_controller controller = loader.getController();

        controller.setEstimateData(estimateDTO,itemDTOS);

        Stage stage = (Stage) estimateTable.getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();

    }

    private void setActionReColumn(){
        clmActionsRE.setCellFactory(param->new TableCell<RepairEstimateDTO,Void>(){
            private final Button btnEdit = new Button("Edit");
            private final Button btnView = new Button("View");
            private final Button btnCreateJob = new Button("Create Job");

            {
                btnEdit.getStyleClass().add("customer-edit-button");
                btnView.getStyleClass().add("customer-view-button");
                btnCreateJob.getStyleClass().add("create-job-button");

                btnEdit.setOnAction(event -> {
                    RepairEstimateDTO estimateDTO = getTableView().getItems().get(getIndex());

                    ObservableList<RepairEstimateItemDTO> estimateItemDTOS =
                            FXCollections.observableArrayList(service.loadEstimateItemTable(estimateDTO.getId()));
                    try {
                        openUpdateEstimatePage(estimateDTO,estimateItemDTOS);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });

                btnView.setOnAction(event -> {
                    RepairEstimateDTO estimateDTO = getTableView().getItems().get(getIndex());
                });

                btnCreateJob.setOnAction(event -> {
                    RepairEstimateDTO estimateDTO = getTableView().getItems().get(getIndex());
                });
            }
            @Override
            protected void updateItem(Void item, boolean empty){
                super.updateItem(item,empty);

                if (empty) {
                    setGraphic(null);
                }else{
                    HBox buttonContain = new HBox(8);
                    buttonContain.setAlignment(Pos.CENTER);

                    RepairEstimateDTO estimateDTO = getTableView().getItems().get(getIndex());

                    if (estimateDTO.getStatus().equals("PENDING")) {
                        buttonContain.getChildren().addAll(btnEdit,btnView);
                    } else if (estimateDTO.getStatus().equals("ACCEPTED")) {
                        buttonContain.getChildren().addAll(btnView,btnCreateJob);
                    } else if (estimateDTO.getStatus().equals("REJECTED")) {
                        buttonContain.getChildren().add(btnView);
                    }

                    setGraphic(buttonContain);
                }
            }

        });
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadTotalEstimateCardData();
        loadTotalRepairJobCardValue();
        loadTotalInProgressJobsCardValue();
        loadTotalCompletedJobsCardValue();
        loadRepairEstimateStatusFilterData();

        setActionReColumn();

        estimateSearchField.textProperty().addListener(
            (observableValue, oldValue, newValue) ->{
                loadRepairEstimateTableData();
            }
        );

        cmbFilterStatusEstimate.valueProperty().addListener(
            (observableValue, oldValue, newValue) ->{
                loadRepairEstimateTableData();
            });

        loadRepairEstimateTableData();

        clmEstimateCodeRE.setCellValueFactory((new PropertyValueFactory<>("estimateCode")));
        clmCustomerRE.setCellValueFactory(new PropertyValueFactory<>("customerCode"));
        clmDeviceRE.setCellValueFactory(new PropertyValueFactory<>("deviceName"));
        clmEstimateDateRE.setCellValueFactory(new PropertyValueFactory<>("estimateDate"));
        clmEstimatedAmountRE.setCellValueFactory(new PropertyValueFactory<>("estimatedAmount"));
        clmExpectedCompletionRE.setCellValueFactory(new PropertyValueFactory<>("expectedCompletionDate"));
        clmStatusRE.setCellValueFactory(new PropertyValueFactory<>("status"));


    }
}
