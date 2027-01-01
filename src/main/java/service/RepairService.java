package service;

import javafx.collections.ObservableList;
import model.RepairEstimateDTO;
import model.RepairEstimateItemDTO;
import model.RepairEstimateSpareParts;
import model.TechnicianDTO;

import java.util.List;

public interface RepairService {
    Integer getTotalEstimateCount();

    Integer getTotalRepairJobsCount();

    Integer getTotalInprogressJobsCount();

    Integer getTotalCompletedJobsCount();

    List<RepairEstimateDTO> getRepairEstimateTableData(String searchText, String status);

    List<RepairEstimateItemDTO> loadEstimateItemTable(int id);

    List<TechnicianDTO> getTechnicians();

    Boolean UpdateEstimateDate(RepairEstimateDTO dto, List<Integer> deleteItemIds, ObservableList<RepairEstimateItemDTO> items);

    List<RepairEstimateSpareParts> getActiveSpareParts();
}
