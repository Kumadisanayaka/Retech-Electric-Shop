package service;

import javafx.collections.ObservableList;
import model.RepairRequestDTO;
import model.RepairStatusSummaryDTO;

import java.math.BigDecimal;
import java.util.List;

public interface MainDashboardService {

    Integer getTotalCustomer();

    Integer getTotalActiveRepairs();

    Integer getTotalReadyForCollection();

    Integer getTotalLowStockSpareParts();

    BigDecimal getTodaysRevenue();

    List<RepairRequestDTO> getRecentRepairRequast();

    List<RepairStatusSummaryDTO> getRepairStatusSummery();
}
