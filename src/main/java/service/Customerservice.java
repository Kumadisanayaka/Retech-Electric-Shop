package service;

import model.CustomerDTO;

import java.util.List;

public interface Customerservice {

    List<CustomerDTO> getCustomerTableData(String searchtxt);

    Boolean updateCustomer(CustomerDTO customerDTO);

    String genarateCustomerCode();

    Boolean saveNewCustomer(CustomerDTO dto);
}
