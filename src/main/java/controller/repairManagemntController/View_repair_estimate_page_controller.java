package controller.repairManagemntController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class View_repair_estimate_page_controller {

    @FXML
    private Button cancelButton;

    @FXML
    private TableColumn<?, ?> clmDescription;

    @FXML
    private TableColumn<?, ?> clmQuantity;

    @FXML
    private TableColumn<?, ?> clmSubtotal;

    @FXML
    private TableColumn<?, ?> clmType;

    @FXML
    private TableColumn<?, ?> clmUnitPrice;

    @FXML
    private Button editEstimateButton;

    @FXML
    private Label lblAdditionalNotes;

    @FXML
    private Label lblBrand;

    @FXML
    private Label lblCustomerName;

    @FXML
    private Label lblDeviceName;

    @FXML
    private Label lblEstimateCode;

    @FXML
    private Label lblEstimateDate;

    @FXML
    private Label lblEstimateStatus;

    @FXML
    private Label lblEstimatedDays;

    @FXML
    private Label lblExpectedCompletionDate;

    @FXML
    private Label lblModelName;

    @FXML
    private Label lblPhoneNumber;

    @FXML
    private Label lblPreparedByEmployee;

    @FXML
    private Label lblTotalEstimatedAmount;

    @FXML
    private TableView<?> tblCustomerAndDeviceInformation;

    @FXML
    void cancelButtonOnAction(ActionEvent event) {

    }

    @FXML
    void editEstimateButtonOnAction(ActionEvent event) {

    }

}
