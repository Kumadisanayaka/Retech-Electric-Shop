package model;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class RepairEstimateDTO {

    private int id;
    private int deviceId;
    private int employeeId;
    private int estimatedDays;
    private String employeeCode;
    private String estimateCode;
    private String customerCode;
    private String deviceCode;
    private String customerName;
    private String deviceName;
    private LocalDate estimateDate;
    private BigDecimal estimatedAmount;
    private LocalDate expectedCompletionDate;
    private String status;
    private String note;
}
