package dao;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.RepairRequestDTO;
import model.RepairStatusSummaryDTO;
import util.DBConnection;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MainDashboardDAO {

    Connection connection = DBConnection.getInstance().getConnection();

    public Integer findTotalCustomerCount() {

        String sql = "SELECT COUNT(*) FROM customers ";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet rs = preparedStatement.executeQuery();

            if (rs.next()){
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    public Integer findTotalActiveRepairCount() {

        String sql = "SELECT COUNT(*) FROM repair_jobs WHERE status IN ('PENDING','IN_PROGRESS') ";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet rs = preparedStatement.executeQuery();

            if (rs.next()) {

                return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    public Integer findTotalReadyForCollection() {

        String sql = "SELECT COUNT(*) FROM repair_jobs WHERE status IN('READY') ";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet rs = preparedStatement.executeQuery();

            if (rs.next()) {

                return rs.getInt(1);

            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    public Integer findTotalLowStockSpareParts() {

        String sql = "SELECT COUNT(*) FROM spare_parts WHERE stock_quantity <= reorder_level ";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet rs = preparedStatement.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    public BigDecimal findTodaysRevenue() {

        String sql = "SELECT COALESCE(SUM(amount),0) FROM payments WHERE DATE(payment_date) = CURDATE() ";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet rs = preparedStatement.executeQuery();

            if (rs.next()){
                return rs.getBigDecimal(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        
        return null;
    }

    public List<RepairRequestDTO> findRecentRepairRequast() {

        List<RepairRequestDTO> repairRequestDTOS = new ArrayList<>();

        String sql = """
                SELECT
                    r.job_code,
                    CONCAT(c.first_name, ' ', c.last_name) AS customer_name,
                    d.device_name,
                    r.created_at,
                    r.status
                FROM repair_jobs r
                JOIN repair_estimates e
                    ON r.estimate_id = e.id
                JOIN devices d 
                    ON e.device_id = d.id
                JOIN customers c 
                    ON d.customer_id = c.id
                ORDER BY r.created_at DESC LIMIT 5
                """ ;

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()){
                RepairRequestDTO dto = new RepairRequestDTO();
                dto.setJobCode(rs.getString("job_code"));
                dto.setCustomerName(rs.getString("customer_name"));
                dto.setDeviceName(rs.getString("device_name"));
                Timestamp timestamp = rs.getTimestamp("created_at");
                dto.setCreatedAt(timestamp.toLocalDateTime());
                dto.setStatus(rs.getString("status"));

                repairRequestDTOS.add(dto);
            }

            return repairRequestDTOS;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public List<RepairStatusSummaryDTO> findRepairStatusSummery() {

        List<RepairStatusSummaryDTO> repairStatusSummaryDTOS = new ArrayList<>();

        String sql = "SELECT status, COUNT(*) AS job_count " +
                "FROM repair_jobs " +
                "GROUP BY status";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()){

                RepairStatusSummaryDTO dto = new RepairStatusSummaryDTO();
                dto.setJobCount(rs.getInt("job_count"));
                dto.setStatus(rs.getString("status"));

                repairStatusSummaryDTOS.add(dto);
            }
            return repairStatusSummaryDTOS;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
