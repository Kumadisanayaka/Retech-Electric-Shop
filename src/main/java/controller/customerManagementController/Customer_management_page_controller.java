package controller.customerManagementController;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import model.CustomerDTO;
import scene.SceneManager;
import service.Customerservice;
import service.impl.CustomerServiceImpl;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class Customer_management_page_controller implements Initializable {

    private final Customerservice service = new CustomerServiceImpl();


    @FXML
    private Button addCustomerButton;

    @FXML
    private TableColumn<CustomerDTO, Void> clmAction;

    @FXML
    private TableColumn<CustomerDTO, String> clmAddress;

    @FXML
    private TableColumn<CustomerDTO, String> clmCustomerCode;

    @FXML
    private TableColumn<CustomerDTO, String> clmEmail;

    @FXML
    private TableColumn<CustomerDTO, String> clmFullName;

    @FXML
    private TableColumn<CustomerDTO, String> clmPhoneNumber;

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
    private TableView<CustomerDTO> tblCustomer;

    @FXML
    void addCustomerButtonOnAction(ActionEvent event) {

        Stage stage = (Stage) addCustomerButton.getScene().getWindow();
        stage.close();

        SceneManager.switchPage("/view/add_customer_page.fxml");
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

    private void loadCustomerTableData(){

        String searchTxt = customerSearchField.getText();
        ObservableList<CustomerDTO> customerTableData =
                FXCollections.observableArrayList(service.getCustomerTableData(searchTxt));
        tblCustomer.setItems(customerTableData);
    }

    private void setActionColumn(){

        clmAction.setCellFactory(param -> new TableCell<CustomerDTO, Void>(){

            private final Button btnEdit = new Button("Edit");
            private final Button btnView = new Button("View");

            {
                btnEdit.getStyleClass().add("customer-edit-button");
                btnView.getStyleClass().add("customer-view-button");

                btnEdit.setOnAction(event -> {
                    CustomerDTO customer = getTableView().getItems().get(getIndex());

                    try {
                        openUpdateCustomerPage(customer);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                });

                btnView.setOnAction(event -> {
                    CustomerDTO customer = getTableView().getItems().get(getIndex());

                    try {
                        viewCustomerDetails(customer);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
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
                    buttonContain.getChildren().addAll(btnEdit,btnView);
                    setGraphic(buttonContain);
                }
            }

        });
    }

    private void openUpdateCustomerPage(CustomerDTO dto) throws IOException {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/update_customer_page.fxml"));

        Parent root = loader.load();

        Update_customer_page_controller controller = loader.getController();

        controller.setCustomer(dto);

        Stage stage = (Stage) tblCustomer.getScene().getWindow();

        stage.setScene(new Scene(root));
        stage.show();

    }

    private void viewCustomerDetails(CustomerDTO dto) throws IOException {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/view_customer_page.fxml"));

        Parent root = loader.load();

        View_customer_controller_page controller = loader.getController();

        controller.setCustomer(dto);

        Stage stage = (Stage) tblCustomer.getScene().getWindow();

        stage.setScene(new Scene(root));
        stage.show();

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        setActionColumn();

        customerSearchField.textProperty().addListener(
                (observableValue, oldValue, newValue) -> {
                    loadCustomerTableData();
                });

        loadCustomerTableData();


        clmCustomerCode.setCellValueFactory(
                new PropertyValueFactory<>("code")
        );

        clmFullName.setCellValueFactory(
                new PropertyValueFactory<>("fullName"));

        clmPhoneNumber.setCellValueFactory(
                new PropertyValueFactory<>("phone"));

        clmEmail.setCellValueFactory(
                new PropertyValueFactory<>("email"));

        clmAddress.setCellValueFactory(
                new PropertyValueFactory<>("address"));
    }
}
