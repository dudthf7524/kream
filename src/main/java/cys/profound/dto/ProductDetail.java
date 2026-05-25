package cys.profound.dto;

import cys.profound.domain.ProductOption;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ProductDetail {
    private Long id;
    private String productCategory;
    private String productName;
    private String productContent;
    private String productImgUrl;
    private Integer productPrice;
    private List<ProductOptionDTO> option;
}
