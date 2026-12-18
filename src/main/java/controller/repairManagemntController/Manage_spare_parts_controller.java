package controller.repairManagemntController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class Manage_spare_parts_controller {

    @FXML
    private Button addPartButton;

    @FXML
    private TableColumn<?, ?> clmAction;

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
    private Button closeButton;

    @FXML
    private ComboBox<?> cmbRepairJob;

    @FXML
    private ComboBox<?> cmbSparePart;

    @FXML
    private Label lblCustomer;

    @FXML
    private Label lblDevice;

    @FXML
    private Label lblJobCode;

    @FXML
    private Label lblTotalUsedPartsCost;

    @FXML
    private Button loadJobButton;

    @FXML
    private TableView<?> tblUsedSpareParts;

    @FXML
    private TextField txtQuantity;

    @FXML
    void addPartButtonOnAction(ActionEvent event) {

    }

    @FXML
    void closeButtonOnAction(ActionEvent event) {

    }

    @FXML
    void loadJobButtonOnAction(ActionEvent event) {

    }

}
