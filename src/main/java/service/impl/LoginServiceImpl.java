package service.impl;

import service.LoginService;
import util.DBConnection;
import util.FormValidator;

import java.sql.Connection;

public class LoginServiceImpl implements LoginService {

    Connection connection = DBConnection.getInstance().getConnection();

    @Override
    public boolean checkUserNameAddPassword(String userName, String password) {
        if (FormValidator.isValidUsername(userName) && FormValidator.isValidPassword(password)) {



        }
        return true;
    }
}
