package cys.profound.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ProductDTO {
    private Long id;
    private String categoryName;
    private String productName;
    private String productContent;
    private String productImgUrl;
    private Integer productPrice;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;
}
