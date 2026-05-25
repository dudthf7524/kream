package cys.profound.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProductOptionViewDto {

    private Long id;
    private String productContent;
    private String productImgUrl;
    private String productName;
    private Integer productPrice;
    private String categoryName;
    private Integer count;
    private String size;
}
