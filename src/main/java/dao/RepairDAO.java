package dao;

import model.RepairEstimateDTO;
import model.RepairRequestDTO;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RepairDAO {

    Connection connection = DBConnection.getInstance().getConnection();

    public Integer getTotalEstimate() {

        String sql = "SELECT COUNT(*) FROM repair_estimates ";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getInt(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    public Integer getTotalRepairJobs() {

        String sql = "SELECT COUNT(*) FROM repair_jobs ";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getInt(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public Integer getTotalInprogressJobs() {

        String sql = "SELECT COUNT(*) FROM repair_jobs WHERE status = 'IN_PROGRESS' ";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public Integer getTotalCompletedJobsCount() {

        String sql = "SELECT COUNT(*) FROM repair_jobs WHERE status = 'COMPLETED' ";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public List<RepairEstimateDTO> getRepairEstimateTableData(String searchText, String status) {

        List<RepairEstimateDTO> estimateDTOS = new ArrayList<>();

        String sql = """
                 SELECT 
                    re.id,
                    re.device_id,
                    re.employee_id,
                    e.employee_code,
                    re.estimate_code,
                    c.customer_code,
                    re.estimated_days,
                    CONCAT(c.first_name, ' ', c.last_name) AS customer_name,
                    d.device_name,
                    DATE(re.created_at) AS estimate_date,
                    re.estimated_amount,
                    re.expected_completion_date,
                    re.status
                 FROM repair_estimates re
                 JOIN employees e ON re.employee_id = e.id
                 JOIN devices d ON re.device_id = d.id
                 JOIN customers c ON d.customer_id = c.id
        """;

        if (status != null && !status.equals("ALL")) {
            sql += """
                    WHERE re.status = ?
                    """;
        }

        if (searchText != null && !searchText.trim().isEmpty()) {

            if (status != null && !status.equals("ALL")) {
                sql += """
                        AND (
                        """;
            }else{
                sql += """
                        WHERE (
                        """;
            }

            sql += """
                    re.estimate_code LIKE ?
                    OR CONCAT(c.first_name, ' ', c.last_name) LIKE ? 
                    OR device_name LIKE ? 
                    """;

        }

        sql += " ORDER BY re.created_at DESC ";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);

            if (status != null && !status.equals("ALL")) {
                ps.setString(1,status);
            }

            if (searchText != null && !searchText.trim().isEmpty()) {

                String searchValue = "%" + searchText.trim() + "%";

                if (status != null && !status.equals("ALL")) {

                    ps.setString(2,searchValue);
                    ps.setString(3,searchValue);
                    ps.setString(4,searchValue);
                }else{
                    ps.setString(1,searchValue);
                    ps.setString(2,searchValue);
                    ps.setString(3,searchValue);
                }
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                RepairEstimateDTO dto = new RepairEstimateDTO();
                dto.setId(rs.getInt("id"));
                dto.setDeviceId(rs.getInt("device_id"));
                dto.setEmployeeId(rs.getInt("employee_id"));
                dto.setEmployeeCode(rs.getString("employee_code"));
                dto.setEstimateCode(rs.getString("estimate_code"));
                dto.setCustomerCode(rs.getString("customer_code"));
                dto.setCustomerName(rs.getString("customer_name"));
                dto.setDeviceName(rs.getString("device_name"));
                dto.setEstimateDate(rs.getDate("estimate_date").toLocalDate());
                dto.setEstimatedAmount(rs.getBigDecimal("estimated_amount"));
                dto.setEstimatedDays(rs.getInt("estimated_days"));
                dto.setExpectedCompletionDate(rs.getDate("expected_completion_date").toLocalDate());
                dto.setStatus(rs.getString("status"));
                estimateDTOS.add(dto);

            }

            return estimateDTOS;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
}
