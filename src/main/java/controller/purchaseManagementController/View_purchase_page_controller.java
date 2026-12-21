package controller.purchaseManagementController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class View_purchase_page_controller {

    @FXML
    private Button backButton;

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
    private Button editPurchaseButton;

    @FXML
    private Label lblNotes;

    @FXML
    private Label lblPurchaseCode;

    @FXML
    private Label lblPurchaseDate;

    @FXML
    private Label lblRecordedBy;

    @FXML
    private Label lblStatus;

    @FXML
    private Label lblSupplier;

    @FXML
    private Label lblTotalAmount;

    @FXML
    private TableView<?> tblPurchasedSpareParts;

    @FXML
    void backButtonOnAction(ActionEvent event) {

    }

    @FXML
    void editPurchaseButtonOnAction(ActionEvent event) {

    }

}
