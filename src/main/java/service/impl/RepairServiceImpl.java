package service.impl;

import dao.RepairDAO;
import model.RepairEstimateDTO;
import service.RepairService;

import java.util.List;

public class RepairServiceImpl implements RepairService {

    private final RepairDAO dao = new RepairDAO();

    @Override
    public Integer getTotalEstimateCount() {
        return dao.getTotalEstimate();
    }

    @Override
    public Integer getTotalRepairJobsCount() {
        return dao.getTotalRepairJobs();
    }

    @Override
    public Integer getTotalInprogressJobsCount() {
        return dao.getTotalInprogressJobs();
    }

    @Override
    public Integer getTotalCompletedJobsCount() {
        return dao.getTotalCompletedJobsCount();
    }

    @Override
    public List<RepairEstimateDTO> getRepairEstimateTableData(String searchText, String status) {
        return dao.getRepairEstimateTableData(searchText,status);
    }
}
