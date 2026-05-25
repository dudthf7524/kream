package cys.profound.service;

import cys.profound.domain.Product;
import cys.profound.domain.ProductOption;
import cys.profound.dto.ProductOptionDTO;
import cys.profound.repository.ProductOptionRepository;
import cys.profound.repository.ProductRepository;
import cys.profound.user.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductOptionService {
    private final ProductOptionRepository productOptionRepository;
    private final ProductRepository productRepository;

    public List<ProductOptionDTO> ProductOptionListByProductId(Long productId) {
        List<ProductOption> productOptions = productOptionRepository.findByProductId(productId);
        List<ProductOptionDTO> productOptionDTOS = new ArrayList<>();

        for (ProductOption productOption : productOptions) {
            ProductOptionDTO productOptionDTO = ProductOptionDTO.builder()
                    .id(productOption.getId())
                    .size(productOption.getSize())
                    .count(productOption.getCount())
                    .productName(productOption.getProduct().getProductName())
                    .productImgUrl(productOption.getProduct().getProductImgUrl())
                    .build();
            productOptionDTOS.add(productOptionDTO);
        }
        return productOptionDTOS;
    }

    public void productOptionCreate(ProductOptionDTO productOptionDTO, Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 상품 아이디입니다."));
        ProductOption productOption = ProductOption.builder()
                .size(productOptionDTO.getSize())
                .count(productOptionDTO.getCount())
                .product(product)
                .build();
        productOptionRepository.save(productOption);
    }

    public void productOptionDelete(Long product_option_id){
        productOptionRepository.deleteById(product_option_id);
    }

}
