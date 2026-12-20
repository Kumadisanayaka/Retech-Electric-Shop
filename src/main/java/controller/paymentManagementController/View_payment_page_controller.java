package controller.paymentManagementController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class View_payment_page_controller {

    @FXML
    private Button backButton;

    @FXML
    private Label lblCustomerName;

    @FXML
    private Label lblInvoiceCode;

    @FXML
    private Label lblInvoiceTotal;

    @FXML
    private Label lblInvoiceType;

    @FXML
    private Label lblPaymentAmount;

    @FXML
    private Label lblPaymentCode;

    @FXML
    private Label lblPaymentDateTime;

    @FXML
    private Label lblPaymentMethod;

    @FXML
    private Label lblReferenceNumber;

    @FXML
    private TextArea textAreaNotes;

    @FXML
    void backButtonOnAction(ActionEvent event) {

    }

}
