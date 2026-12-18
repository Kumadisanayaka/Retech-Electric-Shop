package controller.repairManagemntController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class Return_device_page_controller {

    @FXML
    private Button cancelButton;

    @FXML
    private ComboBox<?> cmbRepairJob;

    @FXML
    private DatePicker datePickerReturnDate;

    @FXML
    private Label lblCustomer;

    @FXML
    private Label lblDevice;

    @FXML
    private Label lblJobCode;

    @FXML
    private Button loadJobButton;

    @FXML
    private Button saveReturnButton;

    @FXML
    private TextArea textAreaNotes;

    @FXML
    private TextField txtReceivedBy;

    @FXML
    void cancelButtonOnAction(ActionEvent event) {

    }

    @FXML
    void loadJobButtonOnAction(ActionEvent event) {

    }

    @FXML
    void saveReturnButtonOnAction(ActionEvent event) {

    }

}
