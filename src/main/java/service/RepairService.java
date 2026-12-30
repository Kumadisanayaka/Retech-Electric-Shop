package service;

import model.RepairEstimateDTO;
import model.RepairEstimateItemDTO;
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
}
