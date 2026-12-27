package service.impl;

import dao.CustomerDAO;
import model.CustomerDTO;
import service.Customerservice;

import java.util.List;

public class CustomerServiceImpl implements Customerservice {

    private final CustomerDAO dao = new CustomerDAO();

    @Override
    public List<CustomerDTO> getCustomerTableData(String searchtxt) {
        return dao.getCustomerListBySearchText(searchtxt);
    }

    @Override
    public Boolean updateCustomer(CustomerDTO customerDTO) {
        return dao.updateCustomer(customerDTO);
    }

    @Override
    public String genarateCustomerCode() {
        return dao.genarateCode();
    }

    @Override
    public Boolean saveNewCustomer(CustomerDTO dto) {
        return dao.saveCustomer(dto);
    }
}
