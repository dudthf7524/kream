package cys.profound.address.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddressList {
    private Long id;
    private String name;
    private String phone;
    private String zipCode;
    private String address;
    private String detailAddress;
    private boolean isDefault;
}
