package cys.profound.repository;

import cys.profound.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
public interface CategoryRepository extends JpaRepository<Category, Long> {
    boolean existsByCategoryCode(String categoryCode);

    @Query(
            value = "SELECT * FROM category WHERE category_code = :categoryCode",
            nativeQuery = true
    )
    Category findByCategoryCode(@Param("categoryCode") String categoryCode);

}
