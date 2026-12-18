package controller.sparePartsManagementController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class Add_spare_parts_page_controller {

    @FXML
    private Button cancelButton;

    @FXML
    private Button clearButton;

    @FXML
    private ComboBox<?> cmbCategory;

    @FXML
    private ComboBox<?> cmbStatus;

    @FXML
    private Button saveSparePartButton;

    @FXML
    private TextArea textAreaDescription;

    @FXML
    private TextField txtBrand;

    @FXML
    private TextField txtInitialStockQuantity;

    @FXML
    private TextField txtPartCode;

    @FXML
    private TextField txtPartName;

    @FXML
    private TextField txtPurchasePrice;

    @FXML
    private TextField txtReorderLevel;

    @FXML
    private TextField txtSellingPrice;

    @FXML
    void cancelButtonOnAction(ActionEvent event) {

    }

    @FXML
    void clearButtonOnAction(ActionEvent event) {

    }

    @FXML
    void saveSparePartButtonOnAction(ActionEvent event) {

    }

}
