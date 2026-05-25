package cys.profound.address.repository;

import cys.profound.address.domain.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface AddressRepository extends JpaRepository<Address, Long> {
    @Query(
            value = "SELECT * FROM address WHERE user_id = :userId",
            nativeQuery = true
    )
    List<Address> findByUserId(@Param("userId") Long userId);

    @Query(
            value = "SELECT * FROM address WHERE user_id = :userId AND is_default = true",
            nativeQuery = true
    )
    Address findByUserIdAndIsDefaultTrue(@Param("userId") Long userId);

}
