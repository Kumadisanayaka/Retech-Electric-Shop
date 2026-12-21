package controller.supplierManagementController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class View_supplier_page_controller {

    @FXML
    private Button backButton;

    @FXML
    private TableColumn<?, ?> clmPartCode;

    @FXML
    private TableColumn<?, ?> clmPartName;

    @FXML
    private TableColumn<?, ?> clmPurchasePrice;

    @FXML
    private Button editSupplierButton;

    @FXML
    private Label lblAddress;

    @FXML
    private Label lblContactPerson;

    @FXML
    private Label lblEmail;

    @FXML
    private Label lblPhone;

    @FXML
    private Label lblStatus;

    @FXML
    private Label lblSupplierCode;

    @FXML
    private Label lblSupplierName;

    @FXML
    private TableView<?> tblSuppliedSpareParts;

    @FXML
    void backButtonOnAction(ActionEvent event) {

    }

    @FXML
    void editSupplierButtonOnAction(ActionEvent event) {

    }

}
