package cys.profound.dto;

import cys.profound.domain.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ProductOptionDTO {
    private Long id;
    private String size;
    private Integer count;
    private String productName;
    private String productImgUrl;
}
