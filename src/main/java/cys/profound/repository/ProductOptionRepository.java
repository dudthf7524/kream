package cys.profound.repository;

import cys.profound.domain.ProductOption;
import cys.profound.dto.ProductOptionViewDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductOptionRepository extends JpaRepository<ProductOption, Long> {

    @Query(value = """
        SELECT 
            p.id               AS id,
            p.product_content  AS productContent,
            p.product_img_url  AS productImgUrl,
            p.product_name     AS productName,
            p.product_price    AS productPrice,
            c.category_name    AS categoryName,
            po.count           AS count,
            po.size            AS size
        FROM product_option po
        JOIN product p ON po.product_id = p.id
        JOIN category c ON p.category_code = c.category_code
        """,
            nativeQuery = true)
    List<ProductOptionViewDto> findProductOptionViews();

    @Query(
            value = "SELECT * FROM product_option WHERE product_id = :productId",
            nativeQuery = true
    )
    List<ProductOption> findByProductId(@Param("productId") Long productId);
}
