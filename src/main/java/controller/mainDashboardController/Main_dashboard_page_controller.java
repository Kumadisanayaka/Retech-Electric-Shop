package controller.mainDashboardController;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.RepairRequestDTO;
import model.RepairStatusSummaryDTO;
import scene.SceneManager;
import service.MainDashboardService;
import service.impl.DashboardServiceImpl;

import java.math.BigDecimal;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class Main_dashboard_page_controller  implements Initializable {

    private final MainDashboardService service = new DashboardServiceImpl();

    @FXML
    private TableColumn<RepairRequestDTO, String> clmCustomer;

    @FXML
    private TableColumn<RepairRequestDTO, String> clmDate;

    @FXML
    private TableColumn<RepairRequestDTO, String> clmDevice;

    @FXML
    private TableColumn<RepairRequestDTO, String> clmJobId;

    @FXML
    private TableColumn<RepairRequestDTO, String> clmStatus;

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
    private Label lblActiveRepairs;

    @FXML
    private Label lblLowStockItems;

    @FXML
    private Label lblReadyCollection;

    @FXML
    private Label lblTodayRevenue;

    @FXML
    private Label lblTotalCustomers;

    @FXML
    private Label lblUserName;

    @FXML
    private Label lblUserRole;

    @FXML
    private Button logoutButton;

    @FXML
    private Button newCustomerButton;

    @FXML
    private Button newInvoiceButton;

    @FXML
    private Button newRepairButton;

    @FXML
    private Button paymentsNavButton;

    @FXML
    private Button purchasesNavButton;

    @FXML
    private PieChart repairStatusChart;

    @FXML
    private Button repairsNavButton;

    @FXML
    private Button reportsNavButton;

    @FXML
    private Button sparePartsNavButton;

    @FXML
    private Button suppliersNavButton;

    @FXML
    private TableView<RepairRequestDTO> tblRecentRepairRequests;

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
    void newCustomerButtonOnAction(ActionEvent event) {

    }

    @FXML
    void newInvoiceButtonOnAction(ActionEvent event) {

    }

    @FXML
    void newRepairButtonOnAction(ActionEvent event) {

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

    private void loadTotalCustomer(){
        Integer totalCustomer = service.getTotalCustomer();
        lblTotalCustomers.setText(String.valueOf(totalCustomer));
    }

    private void loadTotalActiveRepairs(){

        Integer totalActiveRepairs = service.getTotalActiveRepairs();
        lblActiveRepairs.setText(String.valueOf(totalActiveRepairs));

    }

    private void loadTotalReadyForCollection(){
        Integer totalReadyForCollection = service.getTotalReadyForCollection();
        lblReadyCollection.setText(String.valueOf(totalReadyForCollection));
    }

    private void loadTotalLowStockSpareParts(){
        Integer totalLowStockSpareParts = service.getTotalLowStockSpareParts();
        lblLowStockItems.setText(String.valueOf(totalLowStockSpareParts));
    }

    private void loadTodaysRevenue(){
        BigDecimal todaysRevenue = service.getTodaysRevenue();
        lblTodayRevenue.setText("Rs. "+todaysRevenue.toString());
    }

    private void loadRecentRepairRequast(){
        ObservableList<RepairRequestDTO> list = FXCollections.observableArrayList( service.getRecentRepairRequast());
        tblRecentRepairRequests.setItems(list);
    }

    private void loadRepairStatusSummery(){
        List<RepairStatusSummaryDTO> repairStatusSummery = service.getRepairStatusSummery();

        ObservableList<PieChart.Data> chartData = FXCollections.observableArrayList();

        for (RepairStatusSummaryDTO dto : repairStatusSummery ){

            PieChart.Data data = new PieChart.Data(dto.getStatus(),dto.getJobCount());

            chartData.add(data);
        }

        repairStatusChart.setData(chartData);
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        loadTotalCustomer();
        loadTotalActiveRepairs();
        loadTotalReadyForCollection();
        loadTotalLowStockSpareParts();
        loadTodaysRevenue();
        loadRecentRepairRequast();
        loadRepairStatusSummery();

        clmJobId.setCellValueFactory(new PropertyValueFactory<>("jobCode"));
        clmCustomer.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        clmDevice.setCellValueFactory(new PropertyValueFactory<>("deviceName"));
        clmStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        clmDate.setCellValueFactory(new PropertyValueFactory<>("createdAt"));

    }
}
