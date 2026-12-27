package service.impl;

import dao.DeviceDAO;
import model.DeviceDTO;
import service.DeviceService;

import java.util.List;

public class DeviceServiceImpl  implements DeviceService {

    private final DeviceDAO dao = new DeviceDAO();
    @Override
    public List<String> getCustomerCode() {
        return dao.getCustomerCodeList();
    }

    @Override
    public List<DeviceDTO> getDeviceTableDataList(String searchTxt, String customerCode) {
        return dao.collectDeviceTableDataList(searchTxt,customerCode);
    }

    @Override
    public Integer getCustomerId(String customerCode) {
        return dao.findCustomerId(customerCode);
    }

    @Override
    public Boolean updateDevice(DeviceDTO dto) {
        return dao.updateDeviceData(dto);
    }

    @Override
    public String genarateDeviceCode() {
        return dao.genarateDeviceCode();
    }

    @Override
    public Boolean saveNewDevice(DeviceDTO dto) {
        return dao.saveDevice(dto);
    }
}
