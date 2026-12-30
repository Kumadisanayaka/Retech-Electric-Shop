package controller.repairManagemntController;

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

public class Create_repair_estimate_page_controller {

    @FXML
    private Button AddSparePartButton;

    @FXML
    private Button addLabourChargeButton;

    @FXML
    private Button cancelButton;

    @FXML
    private TableColumn<?, ?> clmActions;

    @FXML
    private TableColumn<?, ?> clmDescription;

    @FXML
    private TableColumn<?, ?> clmQuantity;

    @FXML
    private TableColumn<?, ?> clmSubtotal;

    @FXML
    private TableColumn<?, ?> clmUnitPrice;

    @FXML
    private ComboBox<?> cmbCustomerDevice;

    @FXML
    private ComboBox<?> cmbCustomers;

    @FXML
    private ComboBox<?> cmbEmployees;

    @FXML
    private ComboBox<?> cmbStatus;

    @FXML
    private DatePicker datePickerExpectedCompDate;

    @FXML
    private Label lblTotalEstimatedAmount;

    @FXML
    private Button saveEstimateButton;

    @FXML
    private TableView<?> tblEstimateItems;

    @FXML
    private TextArea textAreaAdditionalNotes;

    @FXML
    private TextField txtEstimateCode;

    @FXML
    private TextField txtEstimatedDays;

    @FXML
    void AddSparePartButtonOnAction(ActionEvent event) {

    }

    @FXML
    void addLabourChargeButtonOnAction(ActionEvent event) {

    }

    @FXML
    void cancelButtonOnAction(ActionEvent event) {

    }

    @FXML
    void saveEstimateButtonOnAction(ActionEvent event) {

    }

}
