package controller.deviceManagementController;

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
import model.DeviceDTO;
import scene.SceneManager;
import service.DeviceService;
import service.impl.DeviceServiceImpl;

import java.io.IOException;
import java.lang.runtime.SwitchBootstraps;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class Device_management_page_controller implements Initializable {

    private final DeviceService service = new DeviceServiceImpl();

    @FXML
    private Button addDeviceButton;

    @FXML
    private TableColumn<DeviceDTO, Void> clmAction;

    @FXML
    private TableColumn<DeviceDTO, String> clmBrand;

    @FXML
    private TableColumn<DeviceDTO, String> clmCustomer;

    @FXML
    private TableColumn<DeviceDTO, String> clmDeviceCode;

    @FXML
    private TableColumn<DeviceDTO, String> clmDeviceName;

    @FXML
    private TableColumn<DeviceDTO, String> clmModel;

    @FXML
    private TableColumn<DeviceDTO, String> clmSerialNumber;

    @FXML
    private ComboBox<String> cmbCustomers;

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
    private TableView<DeviceDTO> tblDeviceList;

    @FXML
    private TextField txtSearch;

    @FXML
    void addDeviceButtonOnAction(ActionEvent event) {

        Stage stage = (Stage) addDeviceButton.getScene().getWindow();
        stage.close();

        SceneManager.switchPage("/view/add_device_page.fxml");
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

    private void loadCustomerCode(){
        ObservableList<String> codeList = FXCollections.observableArrayList(service.getCustomerCode());
        cmbCustomers.getItems().add("ALL");
        cmbCustomers.getItems().addAll(codeList);

        cmbCustomers.setValue("ALL");
    }

    private void loadDeviceTableData(){
        String searchtext = txtSearch.getText();
        String customerCode = cmbCustomers.getValue();

        ObservableList<DeviceDTO> deviceDTOS =
                FXCollections.observableArrayList(service.getDeviceTableDataList(searchtext,customerCode));

        tblDeviceList.setItems(deviceDTOS);

    }

    private void setActionColumn(){
        clmAction.setCellFactory(param -> new TableCell<DeviceDTO,Void>(){
            private final Button btnEdit = new Button("Edit");
            private final Button btnView = new Button("View");

            {
                btnEdit.getStyleClass().add("customer-edit-button");
                btnView.getStyleClass().add("customer-view-button");

                btnEdit.setOnAction(event -> {
                    DeviceDTO device = getTableView().getItems().get(getIndex());
                    try {
                        openUpdateDevicePage(device);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                });

                btnView.setOnAction(event -> {
                    DeviceDTO device = getTableView().getItems().get(getIndex());

                    try {
                        openViewDevicePage(device);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty){
                super.updateItem(item,empty);

                if (empty){
                    setGraphic(null);
                }else{
                    HBox buttonContain = new HBox(8);
                    buttonContain.setAlignment(Pos.CENTER);
                    buttonContain.getChildren().addAll(btnEdit,btnView);
                    setGraphic(buttonContain);
                }
            }
        });
    }

    private void openViewDevicePage(DeviceDTO dto) throws IOException {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/view_device_page.fxml"));

        Parent root = loader.load();

        View_device_page_controller controller = loader.getController();

        controller.setDevice(dto);

        Stage stage = (Stage) tblDeviceList.getScene().getWindow();

        stage.setScene(new Scene(root));
        stage.show();
    }

    private void openUpdateDevicePage(DeviceDTO dto) throws IOException{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/update_device_page.fxml"));

        Parent root = loader.load();

        Update_device_page_controller controller = loader.getController();

        controller.setDevice(dto);
        System.out.println("Before Update Page: " + dto.getCustomerCode());

        Stage stage = (Stage) tblDeviceList.getScene().getWindow();

        stage.setScene(new Scene(root));
        stage.show();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadCustomerCode();

        setActionColumn();

        txtSearch.textProperty().addListener(
                (observableValue, oldValue, newValue) ->{
                    loadDeviceTableData();
                });

        cmbCustomers.valueProperty().addListener(
                (observableValue, oldValue, newValue) ->{
                    loadDeviceTableData();
                });

        loadDeviceTableData();

        clmDeviceCode.setCellValueFactory(new PropertyValueFactory<>("deviceCode"));
        clmDeviceName.setCellValueFactory(new PropertyValueFactory<>("deviceName"));
        clmCustomer.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        clmBrand.setCellValueFactory(new PropertyValueFactory<>("brand"));
        clmModel.setCellValueFactory(new PropertyValueFactory<>("model"));
        clmSerialNumber.setCellValueFactory(new PropertyValueFactory<>("serialNumber"));
    }
}
