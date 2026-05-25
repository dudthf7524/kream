package cys.profound.address.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddressDefaultAndList {
    private AddressList defaultAddress;   // isDefault = true
    private List<AddressList> addressList;  // 전체 목록
}
