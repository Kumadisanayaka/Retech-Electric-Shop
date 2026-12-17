package controller.repairManagemntController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class View_repair_job_page_controller {

    @FXML
    private Label clmNotes;

    @FXML
    private TableColumn<?, ?> clmPartCode;

    @FXML
    private TableColumn<?, ?> clmQuantity;

    @FXML
    private Label clmReceivedBy;

    @FXML
    private Label clmReturnDate;

    @FXML
    private TableColumn<?, ?> clmSparePart;

    @FXML
    private TableColumn<?, ?> clmSubtotal;

    @FXML
    private TableColumn<?, ?> clmUnitPrice;

    @FXML
    private Button closeButtonId;

    @FXML
    private Label lblActualCompletionDate;

    @FXML
    private Label lblAssignedTechnician;

    @FXML
    private Label lblCustomerName;

    @FXML
    private Label lblCustomerPhone;

    @FXML
    private Label lblDevice;

    @FXML
    private Label lblEstimateCode;

    @FXML
    private Label lblExpectedCompletionDate;

    @FXML
    private Label lblJobCode;

    @FXML
    private Label lblJobStatus;

    @FXML
    private Label lblStartDate;

    @FXML
    private TableView<?> tblUsedSpareParts;

    @FXML
    private Button updateJobButtonId;

    @FXML
    void closeButtonOnAction(ActionEvent event) {

    }

    @FXML
    void updateJobButtonOnAction(ActionEvent event) {

    }

}
