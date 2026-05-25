package cys.profound.repository;

import cys.profound.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query(
            value = "SELECT * FROM product WHERE category_code = :categoryCode",
            nativeQuery = true
    )
    List<Product> findByCategoryCode(@Param("categoryCode") String categoryCode);


    @Query("""
      SELECT p
      FROM Product p
      JOIN FETCH p.category c
    """)
    List<Product> findProductsWithCategoryNative();
}
