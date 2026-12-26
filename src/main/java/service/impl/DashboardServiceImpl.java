package service.impl;

import dao.MainDashboardDAO;
import javafx.collections.ObservableList;
import model.RepairRequestDTO;
import model.RepairStatusSummaryDTO;
import service.MainDashboardService;

import java.math.BigDecimal;
import java.util.List;

public class DashboardServiceImpl implements MainDashboardService {

    private final MainDashboardDAO dao = new MainDashboardDAO();

    @Override
    public Integer getTotalCustomer() {
        return dao.findTotalCustomerCount();
    }

    @Override
    public Integer getTotalActiveRepairs() {
        return dao.findTotalActiveRepairCount();
    }

    @Override
    public Integer getTotalReadyForCollection() {
        return dao.findTotalReadyForCollection();
    }

    @Override
    public Integer getTotalLowStockSpareParts() {
        return dao.findTotalLowStockSpareParts();
    }

    @Override
    public BigDecimal getTodaysRevenue() {
        return dao.findTodaysRevenue();
    }

    @Override
    public List<RepairRequestDTO> getRecentRepairRequast() {
        return dao.findRecentRepairRequast();
    }

    @Override
    public List<RepairStatusSummaryDTO> getRepairStatusSummery() {
        return dao.findRepairStatusSummery();
    }
}
