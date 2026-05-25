package cys.profound.service;

import cys.profound.domain.Category;
import cys.profound.domain.Product;
import cys.profound.domain.ProductOption;
import cys.profound.dto.*;
import cys.profound.repository.CategoryRepository;
import cys.profound.repository.ProductOptionRepository;
import cys.profound.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductOptionRepository productOptionRepository;
    private final CategoryRepository categoryRepository;

    @Transactional
    public void productCreate(ProductCreate productCreate) {
        Category category = categoryRepository.findByCategoryCode(productCreate.getCategoryCode());
        Product product = Product.builder()
                .category(category)
                .productName(productCreate.getProductName())
                .productContent(productCreate.getProductContent())
                .productPrice(productCreate.getProductPrice())
                .productImgUrl(productCreate.getProductImgUrl())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        productRepository.save(product);
//        if (true) {
//            throw new RuntimeException("강제 롤백 테스트");
//        }
        ProductOption productOption = ProductOption.builder()
                .size(productCreate.getSize())
                .count(productCreate.getCount())
                .product(product)
                .build();
        productOptionRepository.save(productOption);
    }

    public List<ProductList> productListByAll() {
        List<Product> productList = productRepository.findAll();
        List<ProductList> productLists = new ArrayList<>();

        for (Product product : productList) {
            ProductList productListDTO = ProductList.builder()
                    .id(product.getId())
                    .productCategory(product.getCategory().getCategoryCode())
                    .productName(product.getProductName())
                    .productContent(product.getProductContent())
                    .productPrice(product.getProductPrice())
                    .productImgUrl(product.getProductImgUrl())
                    .build();
            productLists.add(productListDTO);
        }
        return productLists;
    }

    public List<ProductList> productListByCategoryCode(String categoryCode) {
        List<Product> productList = productRepository.findByCategoryCode(categoryCode);
        List<ProductList> productLists = new ArrayList<>();

        for (Product product : productList) {
            ProductList productListDTO = ProductList.builder()
                    .id(product.getId())
                    .productCategory(product.getCategory().getCategoryCode())
                    .productName(product.getProductName())
                    .productContent(product.getProductContent())
                    .productPrice(product.getProductPrice())
                    .productImgUrl(product.getProductImgUrl())
                    .build();
            productLists.add(productListDTO);
        }
        return productLists;
    }


    public ProductDetail productDetail(Long id) {
        Optional<Product> optionalProduct = productRepository.findById(id);
        List<ProductOptionDTO> options = productOptionRepository.findByProductId(id)
                .stream()
                .map(o -> ProductOptionDTO.builder()
                        .id(o.getId())
                        .size(o.getSize())
                        .count(o.getCount())
                        .build())
                .toList();
        Product product = optionalProduct.get();
        ProductDetail productDetail = ProductDetail.builder()
                .id(product.getId())
                .productName(product.getProductName())
                .productCategory(product.getCategory().getCategoryCode())
                .productContent(product.getProductContent())
                .productImgUrl(product.getProductImgUrl())
                .productPrice(product.getProductPrice())
                .option(options)
                .build();
        return productDetail;
    }

    public List<ProductDTO> adminProductList() {

//        List<ProductOptionViewDto> productOptions= productOptionRepository.findProductOptionViews();
//        List<ProductDTO> productLists = new ArrayList<>();

//        for (ProductOption productOption : productOptions) {
//            ProductDTO productListDTO = ProductDTO.builder()
//                    .id(productOption.getId())
//                    .categoryName(productOption.getProduct().getCategoryName())
//                    .productName(product.getProductName())
//                    .productContent(product.getProductContent())
//                    .productPrice(product.getProductPrice())
//                    .productImgUrl(product.getProductImgUrl())
//                    .build();
//            productLists.add(productListDTO);
//        }

        List<Product> productList = productRepository.findProductsWithCategoryNative();
        List<ProductDTO> productLists = new ArrayList<>();

        for (Product product : productList) {
            ProductDTO productListDTO = ProductDTO.builder()
                    .id(product.getId())
                    .categoryName(product.getCategory().getCategoryName())
                    .productName(product.getProductName())
                    .productContent(product.getProductContent())
                    .productPrice(product.getProductPrice())
                    .productImgUrl(product.getProductImgUrl())
                    .createAt(product.getCreatedAt())
                    .updateAt(product.getUpdatedAt())
                    .build();
            productLists.add(productListDTO);
        }
        return productLists;
    }
}
