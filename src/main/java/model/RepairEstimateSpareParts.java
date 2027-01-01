package model;

import lombok.*;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class RepairEstimateSpareParts {

    private int id;
    private String partCode;
    private String partName;
    private BigDecimal sellingPrice;
    private int stockQuantity;
}
