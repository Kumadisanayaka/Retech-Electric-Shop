package service.impl;

import dao.RepairDAO;
import javafx.collections.ObservableList;
import model.RepairEstimateDTO;
import model.RepairEstimateItemDTO;
import model.RepairEstimateSpareParts;
import model.TechnicianDTO;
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

    @Override
    public List<RepairEstimateItemDTO> loadEstimateItemTable(int id) {
        return dao.getEstimateItemList(id);
    }

    @Override
    public List<TechnicianDTO> getTechnicians() {
        return dao.getTechnicians();
    }

    @Override
    public Boolean UpdateEstimateDate(RepairEstimateDTO dto, List<Integer> deleteItemIds, ObservableList<RepairEstimateItemDTO> items) {
        return dao.updateEstimate(dto,deleteItemIds,items);
    }

    @Override
    public List<RepairEstimateSpareParts> getActiveSpareParts() {
        return dao.getActiveSpareParts();
    }
}
