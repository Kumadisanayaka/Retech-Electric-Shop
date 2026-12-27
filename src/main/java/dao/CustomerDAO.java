package dao;

import model.CustomerDTO;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

    Connection connection = DBConnection.getInstance().getConnection();

    public List<CustomerDTO> getCustomerListBySearchText(String searchtxt) {

        List<CustomerDTO> customerDTOList = new ArrayList<>();

        String sql = """
        SELECT
            customer_code,
            first_name,
            last_name,
            CONCAT(first_name, ' ', last_name) AS full_name,
            phone, email, address
        FROM customers
        """;

        if (searchtxt != null && !searchtxt.trim().isEmpty()) {

            sql += """
            WHERE customer_code LIKE ?
            OR CONCAT(first_name, ' ', last_name) LIKE ?
            OR phone LIKE ?
            """;
        }

        try {
            PreparedStatement ps = connection.prepareStatement(sql);


            if (searchtxt != null && !searchtxt.trim().isEmpty()) {
                String searchValue = "%" + searchtxt + "%";

                ps.setString(1,searchValue);
                ps.setString(2,searchValue);
                ps.setString(3,searchValue);

            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()){

                CustomerDTO dto = new CustomerDTO();
                dto.setCode(rs.getString("customer_code"));
                dto.setFullName(rs.getString("full_name"));
                dto.setAddress(rs.getString("address"));
                dto.setPhone(rs.getString("phone"));
                dto.setEmail(rs.getString("email"));
                dto.setFirstName(rs.getString("first_name"));
                dto.setLastName(rs.getString("last_name"));

                customerDTOList.add(dto);
            }

            return customerDTOList;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public Boolean updateCustomer(CustomerDTO customerDTO) {

        String sql = "UPDATE " +
                " customers SET " +
                " first_name = ?, " +
                " last_name = ?, " +
                " phone = ?, " +
                " email = ?, " +
                "address = ? WHERE customer_code = ? ";


        try {
            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1,customerDTO.getFirstName());
            ps.setString(2,customerDTO.getLastName());
            ps.setString(3,customerDTO.getPhone());
            ps.setString(4,customerDTO.getEmail());
            ps.setString(5,customerDTO.getAddress());
            ps.setString(6,customerDTO.getCode());

            int row = ps.executeUpdate();

            return row > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public String genarateCode() {

        String sql = "SELECT customer_code FROM customers ORDER BY customer_code DESC LIMIT 1 ";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String lastCustomerCode = rs.getString("customer_code");

                if (lastCustomerCode != null) {
                    String lastCodeStr =lastCustomerCode.substring(3);

                    try {
                        int nextNumber = Integer.parseInt(lastCodeStr) + 1;
                        return "CUS" +String.format("%03d",nextNumber);
                    } catch (NumberFormatException e) {
                        throw new RuntimeException(e);
                    }
                }
            }

            return "CUS001";

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Boolean saveCustomer(CustomerDTO dto) {

        String sql = "INSERT INTO customers ( " +
                " customer_code, " +
                "first_name, " +
                "last_name, " +
                "phone, " +
                "email, " +
                "address) " +
                "VALUES" +
                "(?,?,?,?,?,?) ";

       try {
           PreparedStatement ps = connection.prepareStatement(sql);
           ps.setString(1,dto.getCode());
           ps.setString(2,dto.getFirstName());
           ps.setString(3,dto.getLastName());
           ps.setString(4,dto.getPhone());
           ps.setString(5,dto.getEmail());
           ps.setString(6,dto.getAddress());

           int i = ps.executeUpdate();

           return i > 0;

       } catch (SQLException e) {
           throw new RuntimeException(e);
       }

    }
}
