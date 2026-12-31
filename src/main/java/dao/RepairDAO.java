package dao;

import javafx.collections.ObservableList;
import model.RepairEstimateDTO;
import model.RepairEstimateItemDTO;
import model.RepairRequestDTO;
import model.TechnicianDTO;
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
                    d.device_code,
                    DATE(re.created_at) AS estimate_date,
                    re.estimated_amount,
                    re.expected_completion_date,
                    re.status,
                    re.note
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
                dto.setDeviceCode(rs.getString("device_code"));
                dto.setCustomerName(rs.getString("customer_name"));
                dto.setDeviceName(rs.getString("device_name"));
                dto.setEstimateDate(rs.getDate("estimate_date").toLocalDate());
                dto.setEstimatedAmount(rs.getBigDecimal("estimated_amount"));
                dto.setEstimatedDays(rs.getInt("estimated_days"));
                dto.setExpectedCompletionDate(rs.getDate("expected_completion_date").toLocalDate());
                dto.setStatus(rs.getString("status"));
                dto.setNote(rs.getString("note"));
                estimateDTOS.add(dto);

            }

            return estimateDTOS;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    public List<RepairEstimateItemDTO> getEstimateItemList(int id) {

        List<RepairEstimateItemDTO> itemDTOS = new ArrayList<>();

        String sql = "SELECT * FROM repair_estimate_items WHERE estimate_id = ? ";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1,id);

            ResultSet rs = ps.executeQuery();

            while (rs.next()){

                RepairEstimateItemDTO itemDTO = new RepairEstimateItemDTO();
                itemDTO.setId(rs.getInt("id"));
                itemDTO.setEstimateId(rs.getInt("estimate_id"));
                itemDTO.setSparePartId(rs.getInt("spare_part_id"));
                itemDTO.setDescription(rs.getString("description"));
                itemDTO.setQuantity(rs.getInt("quantity"));
                itemDTO.setUnitPrice(rs.getBigDecimal("unit_price"));
                itemDTO.setSubtotal(rs.getBigDecimal("subtotal"));
                itemDTOS.add(itemDTO);
            }

            return itemDTOS;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<TechnicianDTO> getTechnicians() {

        List<TechnicianDTO> list = new ArrayList<>();

        String sql = "SELECT " +
                "e.id, " +
                "e.employee_code " +
                "FROM employees e " +
                "JOIN job_roles jr ON e.job_role_id = jr.id " +
                "WHERE jr.role_name = 'TECHNICIAN' " +
                "AND e.status = 'ACTIVE' ";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                TechnicianDTO technicianDTO = new TechnicianDTO();
                technicianDTO.setId(rs.getInt("id"));
                technicianDTO.setEmployeeCode(rs.getString("employee_code"));
                list.add(technicianDTO);
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Boolean updateEstimate(RepairEstimateDTO dto, List<Integer> deleteItemIds, ObservableList<RepairEstimateItemDTO> items) {

        return false;

    }
}
