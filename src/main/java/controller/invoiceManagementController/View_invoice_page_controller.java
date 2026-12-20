package controller.invoiceManagementController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class View_invoice_page_controller {

    @FXML
    private Button backButton;

    @FXML
    private TableColumn<?, ?> clmDescription;

    @FXML
    private TableColumn<?, ?> clmQuantity;

    @FXML
    private TableColumn<?, ?> clmSparePart;

    @FXML
    private TableColumn<?, ?> clmSubtotal;

    @FXML
    private TableColumn<?, ?> clmUnitPrice;

    @FXML
    private Button editInvoiceButton;

    @FXML
    private Label lblCustomerName;

    @FXML
    private Label lblInvoiceCode;

    @FXML
    private Label lblInvoiceDate;

    @FXML
    private Label lblInvoiceStatus;

    @FXML
    private Label lblInvoiceType;

    @FXML
    private Label lblNote;

    @FXML
    private Label lblRepairJobCode;

    @FXML
    private Label lblTotalAmount;

    @FXML
    private TableView<?> tblInvoiceItems;

    @FXML
    void backButtonOnAction(ActionEvent event) {

    }

    @FXML
    void editInvoiceButtonOnAction(ActionEvent event) {

    }

}
