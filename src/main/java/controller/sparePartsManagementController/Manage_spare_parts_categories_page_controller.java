package controller.sparePartsManagementController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class Manage_spare_parts_categories_page_controller {

    @FXML
    private Button addCategoryButton;

    @FXML
    private TableColumn<?, ?> clmAction;

    @FXML
    private TableColumn<?, ?> clmCategoryName;

    @FXML
    private TableColumn<?, ?> clmCreateDate;

    @FXML
    private TableColumn<?, ?> clmUpdateDate;

    @FXML
    private Button closeButton;

    @FXML
    private TableView<?> tblCategoriesList;

    @FXML
    private TextField txtSearch;

    @FXML
    void addCategoryButtonOnAction(ActionEvent event) {

    }

    @FXML
    void closeButtonOnAction(ActionEvent event) {

    }

}
