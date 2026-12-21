package controller.purchaseManagementController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class Add_purchase_page_controller {

    @FXML
    private Button addButton;

    @FXML
    private Button cancelButton;

    @FXML
    private Button clearButton;

    @FXML
    private TableColumn<?, ?> clmAction;

    @FXML
    private TableColumn<?, ?> clmPartCode;

    @FXML
    private TableColumn<?, ?> clmQuantity;

    @FXML
    private TableColumn<?, ?> clmSparePart;

    @FXML
    private TableColumn<?, ?> clmSubtotal;

    @FXML
    private TableColumn<?, ?> clmUnitPrice;

    @FXML
    private ComboBox<?> cmbRecordedBy;

    @FXML
    private ComboBox<?> cmbSparePart;

    @FXML
    private ComboBox<?> cmbStatus;

    @FXML
    private ComboBox<?> cmbSupplier;

    @FXML
    private DatePicker datePickerPurchaseDate;

    @FXML
    private Label lblTotalAmount;

    @FXML
    private Button savePurchaseButton;

    @FXML
    private TableView<?> tblPurchaseItems;

    @FXML
    private TextArea textAreaNotes;

    @FXML
    private TextField txtPurchaseCode;

    @FXML
    private TextField txtQuantity;

    @FXML
    private TextField txtUnitPrice;

    @FXML
    void addButtonOnAction(ActionEvent event) {

    }

    @FXML
    void cancelButtonOnAction(ActionEvent event) {

    }

    @FXML
    void clearButtonOnAction(ActionEvent event) {

    }

    @FXML
    void savePurchaseButtonOnAction(ActionEvent event) {

    }

}
