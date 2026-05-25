package cys.profound.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ProductList {
    private Long id;
    private String productCategory;
    private String productName;
    private String productContent;
    private String productImgUrl;
    private Integer productPrice;
}
