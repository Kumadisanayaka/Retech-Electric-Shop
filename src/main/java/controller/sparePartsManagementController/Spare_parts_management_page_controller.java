package controller.sparePartsManagementController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import scene.SceneManager;

public class Spare_parts_management_page_controller {

    @FXML
    private Button addSparePartsButton;

    @FXML
    private TableColumn<?, ?> clmAction;

    @FXML
    private TableColumn<?, ?> clmBrand;

    @FXML
    private TableColumn<?, ?> clmCategory;

    @FXML
    private TableColumn<?, ?> clmPartCode;

    @FXML
    private TableColumn<?, ?> clmPartName;

    @FXML
    private TableColumn<?, ?> clmSellingPrice;

    @FXML
    private TableColumn<?, ?> clmStatus;

    @FXML
    private TableColumn<?, ?> clmStock;

    @FXML
    private ComboBox<?> cmbCategories;

    @FXML
    private ComboBox<?> cmbStatus;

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
    private Button manageCategoriesButton;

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
    private TableView<?> tblSparePartList;

    @FXML
    private TextField txtSearch;

    @FXML
    void addSparePartsButtonOnAction(ActionEvent event) {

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
    void manageCategoriesButtonOnAction(ActionEvent event) {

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
