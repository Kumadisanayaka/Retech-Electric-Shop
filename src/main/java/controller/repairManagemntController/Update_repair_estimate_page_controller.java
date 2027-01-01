package controller.repairManagemntController;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import model.RepairEstimateDTO;
import model.RepairEstimateItemDTO;
import model.TechnicianDTO;
import service.RepairService;
import service.impl.RepairServiceImpl;
import util.AlertShow;
import util.FormValidator;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class Update_repair_estimate_page_controller implements Initializable {

    private final RepairService service = new RepairServiceImpl();
    private List<Integer> originalItemsId;

    @FXML
    private Button AddSparePartButton;

    @FXML
    private Button addLabourChargeButton;

    @FXML
    private Button cancelButton;

    @FXML
    private TableColumn<RepairEstimateItemDTO, Void> clmActions;

    @FXML
    private TableColumn<RepairEstimateItemDTO, String> clmDescription;

    @FXML
    private TableColumn<RepairEstimateItemDTO, String> clmQuantity;

    @FXML
    private TableColumn<RepairEstimateItemDTO, String> clmSubtotal;

    @FXML
    private TableColumn<RepairEstimateItemDTO, String> clmUnitPrice;

    @FXML
    private TextField txtCustomerCode;

    @FXML
    private TextField txtDeviceCode;

    @FXML
    private ComboBox<TechnicianDTO> cmbEmployees;

    @FXML
    private ComboBox<String> cmbStatus;

    @FXML
    private DatePicker datePickerExpectedCompDate;

    @FXML
    private Label lblTotalEstimatedAmount;

    @FXML
    private TableView<RepairEstimateItemDTO> tblEstimateItems;

    @FXML
    private TextArea textAreaAdditionalNotes;

    @FXML
    private TextField txtEstimateCode;

    @FXML
    private TextField txtEstimatedDays;

    @FXML
    private Button updateEstimateButton;

    @FXML
    void AddSparePartButtonOnAction(ActionEvent event) {

        FXMLLoader loader =
                new FXMLLoader(getClass().getResource("/view/dialogs/add-spare-part-dialog.fxml"));

        try {
            Parent root = loader.load();
            Stage dialogStage = new Stage();
            dialogStage.setScene(new Scene(root));

            Stage updateStage = (Stage) AddSparePartButton.getScene().getWindow();

            dialogStage.initOwner(updateStage);
            dialogStage.initModality(Modality.WINDOW_MODAL);

            dialogStage.showAndWait();

        } catch (IOException e) {
            e.printStackTrace();
        }
        Add_spare_parts_dialog_controller controller = loader.getController();

        RepairEstimateItemDTO itemDTO = controller.getSelectedItems();

        if (itemDTO != null) {
            tblEstimateItems.getItems().add(itemDTO);
        }

    }

    @FXML
    void addLabourChargeButtonOnAction(ActionEvent event) {

    }

    @FXML
    void cancelButtonOnAction(ActionEvent event) {

    }

    @FXML
    void updateEstimateButtonOnAction(ActionEvent event) {

        String estimateCode = txtEstimateCode.getText();
        String deviceCode = txtDeviceCode.getText();
        String customerCode = txtCustomerCode.getText();
        Integer estimateDays = Integer.parseInt(txtEstimatedDays.getText());

        if (estimateDays <= 0) {
            AlertShow.showError("Please Enter Positive Number...");
            return;
        }

        Integer employeeId = Integer.valueOf(cmbEmployees.getId());

        if (employeeId == null) {
            AlertShow.showError("Please Select a Employee prepared By...");
            return;
        }

        String status = cmbStatus.getValue();
        if (status == null) {
            AlertShow.showError("Please Select Status...");
            return;
        }

        LocalDate expectedCompletionDeta = datePickerExpectedCompDate.getValue();

        if (!FormValidator.isFutureDate(expectedCompletionDeta)) {
            AlertShow.showError("Please Select a Future Date...");
            return;
        }

        String note = textAreaAdditionalNotes.getText();

        String amountText = lblTotalEstimatedAmount.getText();
        amountText = amountText.replace("Rs.","").replace(",","").trim();
        BigDecimal estimateAmount = new BigDecimal(amountText);

        RepairEstimateDTO dto = new RepairEstimateDTO();
        dto.setEstimateCode(estimateCode);
        dto.setDeviceCode(deviceCode);
        dto.setCustomerCode(customerCode);
        dto.setEstimatedDays(estimateDays);
        dto.setEmployeeId(employeeId);
        dto.setStatus(status);
        dto.setExpectedCompletionDate(expectedCompletionDeta);
        dto.setNote(note);
        dto.setEstimatedAmount(estimateAmount);

        List<Integer> currentItemIds = tblEstimateItems.getItems()
                        .stream().filter(item-> item.getId() !=0)
                        .map(RepairEstimateItemDTO::getId)
                        .toList();

        List<Integer> deleteItemIds = originalItemsId.stream()
                .filter(id->!currentItemIds.contains(id))
                .toList();


        Boolean isUpdated = service.UpdateEstimateDate(dto,deleteItemIds,tblEstimateItems.getItems());

    }

    private void loadTechnicians(){

        ObservableList<TechnicianDTO> technicianDTOS =
                FXCollections.observableArrayList(service.getTechnicians());
        cmbEmployees.setItems(technicianDTOS);
    }

    public void setEstimateData(
            RepairEstimateDTO estimateDTO, List<RepairEstimateItemDTO> itemDTOS){

            originalItemsId = itemDTOS.stream().map(RepairEstimateItemDTO::getId).toList();

            txtEstimateCode.setText(estimateDTO.getEstimateCode());
            txtDeviceCode.setText(estimateDTO.getDeviceCode());
            cmbEmployees.setValue(
                    cmbEmployees.getItems().stream()
                            .filter(technicianDTO ->
                                    technicianDTO.getEmployeeCode().
                                            equals(estimateDTO.getEstimateCode()))
                            .findFirst()
                            .orElse(null)


            );
            cmbStatus.getItems().addAll(
                    "PENDING",
                    "ACCEPTED",
                    "REJECTED"
            );
            cmbStatus.setValue(estimateDTO.getStatus());
            txtEstimatedDays.setText(String.valueOf(estimateDTO.getEstimatedDays()));
            datePickerExpectedCompDate.setValue(estimateDTO.getExpectedCompletionDate());
            tblEstimateItems.setItems((ObservableList<RepairEstimateItemDTO>) itemDTOS);

    }

    private void setActionColumn(){
        clmActions.setCellFactory(param->new TableCell<RepairEstimateItemDTO,Void>(){
            private final Button btnRemove = new Button("Remove");

            {
                btnRemove.getStyleClass().add("estimate-remove-button");

                btnRemove.setOnAction(event -> {
                    RepairEstimateItemDTO itemDTO = getTableView().getItems().get(getIndex());

                    getTableView().getItems().remove(itemDTO);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty){
                super.updateItem(item,empty);

                if (empty) {
                    setGraphic(null);
                }else {
                    setGraphic(btnRemove);
                }
            }
        });
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        cmbEmployees.setConverter(new StringConverter<TechnicianDTO>() {
            @Override
            public String toString(TechnicianDTO technicianDTO) {
                return technicianDTO == null ? "" : technicianDTO.getEmployeeCode();
            }

            @Override
            public TechnicianDTO fromString(String s) {
                return null;
            }
        });
        setActionColumn();
        loadTechnicians();

        clmDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
        clmQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        clmUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        clmSubtotal.setCellValueFactory(new PropertyValueFactory<>("subtotal"));
    }
}
