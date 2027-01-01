package controller.repairManagemntController;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import model.RepairEstimateDTO;
import model.RepairEstimateItemDTO;
import model.RepairEstimateSpareParts;
import service.RepairService;
import service.impl.RepairServiceImpl;

import java.math.BigDecimal;
import java.net.URL;
import java.util.ResourceBundle;

public class Add_spare_parts_dialog_controller implements Initializable {

    private final RepairService service = new RepairServiceImpl();
    private RepairEstimateItemDTO selectedSparePart;

    @FXML
    private Button addSparePartButton;

    @FXML
    private Button cancelButton;

    @FXML
    private ComboBox<RepairEstimateSpareParts> cmbSpareParts;

    @FXML
    private Label lblAvailableStock;

    @FXML
    private Label lblSubtotal;

    @FXML
    private Label lblUnitPrice;

    @FXML
    private TextField txtQuantity;

    @FXML
    void addSparePartButtonOnAction(ActionEvent event) {

        RepairEstimateSpareParts sparePart = cmbSpareParts.getValue();

        if (sparePart != null) {

            BigDecimal unitPrice = sparePart.getSellingPrice();
            int quantity = Integer.parseInt(txtQuantity.getText());
            BigDecimal subTotal = unitPrice.multiply(BigDecimal.valueOf(quantity));

            selectedSparePart = new RepairEstimateItemDTO();

            selectedSparePart.setSubtotal(subTotal);
            selectedSparePart.setQuantity(quantity);
            selectedSparePart.setSparePartId(sparePart.getId());
            selectedSparePart.setUnitPrice(unitPrice);
            selectedSparePart.setDescription(sparePart.getPartName());

            Stage stage = (Stage) addSparePartButton.getScene().getWindow();
            stage.close();

        }
    }

    @FXML
    void cancelButtonOnAction(ActionEvent event) {

    }

    public RepairEstimateItemDTO getSelectedItems() {
        return selectedSparePart;
    }

    private void loadSparePartsCombo(){

        ObservableList<RepairEstimateSpareParts> spareParts =
                FXCollections.observableArrayList(service.getActiveSpareParts());

        cmbSpareParts.setItems(spareParts);

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        loadSparePartsCombo();

        cmbSpareParts.setConverter(new StringConverter<RepairEstimateSpareParts>() {
            @Override
            public String toString(RepairEstimateSpareParts repairEstimateSpareParts) {
                return repairEstimateSpareParts == null ? null : repairEstimateSpareParts.getPartName();
            }

            @Override
            public RepairEstimateSpareParts fromString(String s) {
                return null;
            }
        });

        cmbSpareParts.setOnAction(event->{
            RepairEstimateSpareParts part = cmbSpareParts.getValue();

            if (part != null) {
                Integer stockQuantity = part.getStockQuantity();
                lblAvailableStock.setText(String.valueOf(stockQuantity));
                BigDecimal unitPrice = part.getSellingPrice();
                lblUnitPrice.setText(String.valueOf(unitPrice));
                BigDecimal subTotal = unitPrice.multiply(BigDecimal.valueOf(Integer.parseInt(txtQuantity.getText())));
                lblSubtotal.setText(String.valueOf(subTotal));
            }
        });

    }
}
