package dao;

import model.DeviceDTO;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DeviceDAO {

    Connection connection = DBConnection.getInstance().getConnection();

    public List<String> getCustomerCodeList() {

        List<String> customerCodeList = new ArrayList<>();

        String sql = "SELECT customer_code FROM customers ";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                customerCodeList.add(rs.getString("customer_code"));
            }
            return customerCodeList;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<DeviceDTO> collectDeviceTableDataList(String searchTxt, String customerCode) {

        List<DeviceDTO> deviceDTOS = new ArrayList<>();

        String sql = """
                SELECT 
                    d.id,
                    d.customer_id,
                    CONCAT(c.first_name, ' ', c.last_name) AS customer_name,
                    c.customer_code,
                    d.device_code,
                    d.device_name,
                    d.brand,
                    d.model,
                    d.serial_number
                FROM devices d
                JOIN customers c ON d.customer_id = c.id
                """;

        if (customerCode != null && !customerCode.trim().isEmpty() && !customerCode.equals("ALL")) {

            sql += """
                    WHERE c.customer_code = ?
                    """;
        }

        if (searchTxt != null && !searchTxt.trim().isEmpty()) {

            if (customerCode != null && !customerCode.trim().isEmpty()) {
                sql += """
                        AND (
                        """ ;
            }else{
                sql += """
                        WHERE (
                        """ ;
            }

            sql += """
                    d.device_code LIKE ?
                    OR c.customer_code LIKE ?
                    OR CONCAT(c.first_name, ' ', c.last_name) LIKE ?
                    OR d.device_name LIKE ?
                    OR d.brand LIKE ?
                    OR d.model LIKE ?
                    OR d.serial_number LIKE ?
                    )
                    """;
        }
        
        try {
            PreparedStatement ps = connection.prepareStatement(sql);

            if (customerCode != null && !customerCode.trim().isEmpty() && !customerCode.equals("ALL")) {
                ps.setString(1,customerCode);
            }

            if (searchTxt != null && !searchTxt.trim().isEmpty()) {
                String searchValue = "%" + searchTxt + "%";

                if (customerCode != null && !customerCode.trim().isEmpty() && !customerCode.equals("ALL")) {
                    ps.setString(2,searchValue);
                    ps.setString(3,searchValue);
                    ps.setString(4,searchValue);
                    ps.setString(5,searchValue);
                    ps.setString(6,searchValue);
                    ps.setString(7,searchValue);
                    ps.setString(8,searchValue);
                }else{
                    ps.setString(1,searchValue);
                    ps.setString(2,searchValue);
                    ps.setString(3,searchValue);
                    ps.setString(4,searchValue);
                    ps.setString(5,searchValue);
                    ps.setString(6,searchValue);
                    ps.setString(7,searchValue);
                }
            }
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                DeviceDTO dto = new DeviceDTO();
                dto.setId(rs.getInt("id"));
                dto.setCustomerId(rs.getInt("customer_id"));
                dto.setCustomerName(rs.getString("customer_name"));
                dto.setCustomerCode(rs.getString("customer_code"));
                dto.setDeviceCode(rs.getString("device_code"));
                dto.setDeviceName(rs.getString("device_name"));
                dto.setBrand(rs.getString("brand"));
                dto.setModel(rs.getString("model"));
                dto.setSerialNumber(rs.getString("serial_number"));
                deviceDTOS.add(dto);
            }

            return deviceDTOS;


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public Integer findCustomerId(String customerCode) {

        String sql = "SELECT id FROM customers WHERE customer_code = ? ";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1,customerCode);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("id");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    public Boolean updateDeviceData(DeviceDTO dto) {

        String sql = """
                UPDATE devices SET 
                customer_id = ?,
                device_code = ?,
                device_name = ?,
                brand = ?,
                model = ?,
                serial_number = ?
                WHERE device_code = ?
                """;

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1,dto.getCustomerId());
            ps.setString(2,dto.getDeviceCode());
            ps.setString(3, dto.getDeviceName());
            ps.setString(4, dto.getBrand());
            ps.setString(5, dto.getModel());
            ps.setString(6, dto.getSerialNumber());
            ps.setString(7,dto.getDeviceCode());

            int i = ps.executeUpdate();

            return i > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public String genarateDeviceCode() {

        String sql = "SELECT device_code FROM devices ORDER BY device_code DESC LIMIT 1 ";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String lastDeviceCode = rs.getString("device_code");

                if (lastDeviceCode != null) {

                    try {
                        String lastDeviceCodeStr = lastDeviceCode.substring(3);
                        int nextNumber = Integer.parseInt(lastDeviceCodeStr)+1;

                        return "DEV" +String.format("%03d",nextNumber);
                    } catch (NumberFormatException e) {
                        throw new RuntimeException(e);
                    }

                }
            }

            return "DEV001";

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public Boolean saveDevice(DeviceDTO dto) {

        String sql = """
                INSERT INTO devices (
                customer_id,
                device_code,
                device_name,
                brand,
                model,
                serial_number)
                VALUES(?,?,?,?,?,?)
                """;

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1,dto.getCustomerId());
            ps.setString(2,dto.getDeviceCode());
            ps.setString(3, dto.getDeviceName());
            ps.setString(4, dto.getBrand());
            ps.setString(5, dto.getModel());
            ps.setString(6,dto.getSerialNumber());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
