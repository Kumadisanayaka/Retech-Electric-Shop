package model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class CustomerDTO {

    private String code;
    private String fullName;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private String address;

}
