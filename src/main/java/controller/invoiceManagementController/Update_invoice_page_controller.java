package controller.invoiceManagementController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class Update_invoice_page_controller {

    @FXML
    private Button addItemButton;

    @FXML
    private Button cancelButton;

    @FXML
    private TableColumn<?, ?> clmActionsTabSale;

    @FXML
    private TableColumn<?, ?> clmQuantityTabRepair;

    @FXML
    private TableColumn<?, ?> clmQuantityTabSale;

    @FXML
    private TableColumn<?, ?> clmSparePartTabSele;

    @FXML
    private TableColumn<?, ?> clmSparePartsTabRepair;

    @FXML
    private TableColumn<?, ?> clmSubtotalTabRepair;

    @FXML
    private TableColumn<?, ?> clmSubtotalTabSale;

    @FXML
    private TableColumn<?, ?> clmUnitPriceTabRepair;

    @FXML
    private TableColumn<?, ?> clmUnitPriceTabSale;

    @FXML
    private ComboBox<?> cmbCustomer;

    @FXML
    private ComboBox<?> cmbInvoiceType;

    @FXML
    private ComboBox<?> cmbRepairJob;

    @FXML
    private ComboBox<?> cmbSparePart;

    @FXML
    private DatePicker datePickerInvoiceDate;

    @FXML
    private TabPane invoiceTabPane;

    @FXML
    private Label lblCustomerName;

    @FXML
    private Label lblTotalAmount;

    @FXML
    private Tab tabRepairInvoice;

    @FXML
    private Tab tabSaleInvoice;

    @FXML
    private TableView<?> tblSpareParts;

    @FXML
    private TableView<?> tblUsedSpareParts;

    @FXML
    private TextArea textAreaNotes;

    @FXML
    private TextField txtInvoiceCode;

    @FXML
    private TextField txtLabourCost;

    @FXML
    private TextField txtQuantity;

    @FXML
    private Button updateInvoiceButton;

    @FXML
    void addItemButtonOnAction(ActionEvent event) {

    }

    @FXML
    void cancelButtonOnAction(ActionEvent event) {

    }

    @FXML
    void updateInvoiceButtonOnAction(ActionEvent event) {

    }

}
