package service;

import model.RepairEstimateDTO;

import java.util.List;

public interface RepairService {
    Integer getTotalEstimateCount();

    Integer getTotalRepairJobsCount();

    Integer getTotalInprogressJobsCount();

    Integer getTotalCompletedJobsCount();

    List<RepairEstimateDTO> getRepairEstimateTableData(String searchText, String status);
}
