package controller.paymentManagementController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class Record_payment_management_page_controller {

    @FXML
    private Button cancelButton;

    @FXML
    private ComboBox<?> cmbPaymentMethod;

    @FXML
    private ComboBox<?> cmbUnpaidInvoice;

    @FXML
    private Label lblCustomerName;

    @FXML
    private Label lblInvoiceCode;

    @FXML
    private Label lblInvoiceType;

    @FXML
    private Label lblPaymentDateTime;

    @FXML
    private Button savePaymentButton;

    @FXML
    private TextArea textAreaNotes;

    @FXML
    private TextField txtPaymentAmount;

    @FXML
    private TextField txtPaymentCode;

    @FXML
    private TextField txtReferenceNumber;

    @FXML
    void cancelButtonOnAction(ActionEvent event) {

    }

    @FXML
    void savePaymentButtonOnAction(ActionEvent event) {

    }

}
