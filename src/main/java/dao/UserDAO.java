package dao;

import model.UserDTO;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    Connection connection = DBConnection.getInstance().getConnection();

    public UserDTO findByUsername(String userName){

        String sql = "SELECT * FROM users WHERE username = ? ";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,userName);

            ResultSet rs = preparedStatement.executeQuery();

            if (rs.next()) {
                UserDTO dto = new UserDTO();
                dto.setId(rs.getInt("id"));
                dto.setUserName(rs.getString("username"));
                dto.setPassword(rs.getString("password"));
                dto.setStatus(rs.getString("status"));

                return dto;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}
