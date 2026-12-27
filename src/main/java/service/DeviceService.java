package service;

import model.DeviceDTO;

import java.util.List;

public interface DeviceService {
    List<String> getCustomerCode();

    List<DeviceDTO> getDeviceTableDataList(String searchtxt, String customerCode);

    Integer getCustomerId(String customerCode);

    Boolean updateDevice(DeviceDTO dto);

    String genarateDeviceCode();

    Boolean saveNewDevice(DeviceDTO dto);
}
