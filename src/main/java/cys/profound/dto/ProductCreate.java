package cys.profound.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ProductCreate {
    private String categoryCode;
    private String productName;
    private String productContent;
    private String productImgUrl;
    private Integer productPrice;
    private String size;
    private Integer count;
}
