package dao;

import javafx.collections.ObservableList;
import model.*;
import util.DBConnection;

import java.sql.*;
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

        try {
            connection.setAutoCommit(false);

            updateEstimateData(dto);
            deleteEstimatedItems(deleteItemIds, dto.getId());
            insertNewEstimateItems(items,dto.getId());

            connection.commit();
            return true;


        } catch (SQLException e) {

            try {
                connection.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            throw new RuntimeException(e);
        }finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

    }

    private void updateEstimateData(RepairEstimateDTO dto){

        String sql = """
                UPDATE repair_estimates SET
                employee_id = ?,
                status = ?,
                estimated_days = ?,
                expected_completion_date = ?,
                estimated_amount = ?
                WHERE estimate_code = ?
                """;

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1,dto.getEmployeeId());
            ps.setString(2,dto.getStatus());
            ps.setInt(3,dto.getEstimatedDays());
            ps.setDate(4, Date.valueOf(dto.getExpectedCompletionDate()));
            ps.setBigDecimal(5,dto.getEstimatedAmount());
            ps.setString(6,dto.getEstimateCode());

            int i = ps.executeUpdate();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void deleteEstimatedItems(List<Integer> deleteItemsIds, Integer estimateId){

        String sql = "DELETE FROM " +
                "repair_estimate_items " +
                "WHERE id = ? " +
                "AND estimate_id = ? ";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);

            for (Integer id : deleteItemsIds){

                ps.setInt(1,id);
                ps.setInt(2,estimateId);

            }

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    private void insertNewEstimateItems(List<RepairEstimateItemDTO> currentItems, Integer estimateId){

        String sql = """
                INSERT INTO repair_estimate_items (
                estimate_id,
                spare_part_id,
                description,
                quantity,
                unit_price,
                subtotal )
                VALUES(?,?,?,?,?,?)
                """;

        try {
            PreparedStatement ps  = connection.prepareStatement(sql);
            for (RepairEstimateItemDTO itemDTO : currentItems ){
                ps.setInt(1,itemDTO.getEstimateId());
                ps.setInt(2,itemDTO.getSparePartId());
                ps.setString(3,itemDTO.getDescription());
                ps.setInt(4,itemDTO.getQuantity());
                ps.setBigDecimal(5,itemDTO.getUnitPrice());
                ps.setBigDecimal(6,itemDTO.getSubtotal());
            }

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public List<RepairEstimateSpareParts> getActiveSpareParts() {

        List<RepairEstimateSpareParts> sparePartList = new ArrayList<>();

        String sql = """
                SELECT 
                   id,
                   part_code,
                   part_name,
                   selling_price,
                   stock_quantity
                FROM spare_parts 
                WHERE status = 'ACTIVE'
                AND stock_quantity > 0
                ORDER BY part_name
                """;

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()){

                RepairEstimateSpareParts spareParts = new RepairEstimateSpareParts();
                spareParts.setId(rs.getInt("id"));
                spareParts.setPartCode(rs.getString("part_code"));
                spareParts.setPartName(rs.getString("part_name"));
                spareParts.setSellingPrice(rs.getBigDecimal("selling_price"));
                spareParts.setStockQuantity(rs.getInt("stock_quantity"));

                sparePartList.add(spareParts);

            }

            return sparePartList;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
