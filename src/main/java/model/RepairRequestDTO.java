package model;

import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class RepairRequestDTO {

    private String jobCode;
    private String customerName;
    private String deviceName;
    private LocalDateTime createdAt;
    private String status;
}
