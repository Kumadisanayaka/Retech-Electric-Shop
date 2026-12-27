package model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class DeviceDTO {

    private int id;
    private int customerId;

    private String customerCode;
    private String customerName;

    private String deviceCode;
    private String deviceName;
    private String brand;
    private String model;
    private String serialNumber;
}
