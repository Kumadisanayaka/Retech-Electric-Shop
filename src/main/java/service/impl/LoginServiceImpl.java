package service.impl;

import dao.UserDAO;
import model.UserDTO;
import service.LoginService;
import util.FormValidator;


public class LoginServiceImpl implements LoginService {

    private final UserDAO dao = new UserDAO();

    @Override
    public boolean login(String userName, String password) {

        if (!FormValidator.isValidUsername(userName) || !FormValidator.isValidPassword(password)) {
            return false;
        }

        UserDTO dto = dao.findByUsername(userName);

        if (dto == null) {
            return false;
        }

        if (!dto.getStatus().equals("ACTIVE")) {
            return false;
        }

        if (dto.getPassword().equals(password)) {
            return true;
        }

        return false;
    }
}
