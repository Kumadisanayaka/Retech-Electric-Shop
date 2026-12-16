package controller.repairManagemntController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class Create_repair_job_page_controller {

    @FXML
    private Button cancelButton;

    @FXML
    private Button createJobButton;

    @FXML
    private TextField customerNameField;

    @FXML
    private TextField deviceNameField;

    @FXML
    private TextField estimateCodeField;

    @FXML
    private DatePicker expectedDatePicker;

    @FXML
    private TextField jobCodeField;

    @FXML
    private TextArea jobNotesArea;

    @FXML
    private DatePicker startDatePicker;

    @FXML
    private ComboBox<?> technicianComboBox;

    @FXML
    void cancelButtonOnAction(ActionEvent event) {

    }

    @FXML
    void createJobButtonOnAction(ActionEvent event) {

    }

}
