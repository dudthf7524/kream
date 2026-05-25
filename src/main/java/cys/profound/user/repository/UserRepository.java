package cys.profound.user.repository;

import cys.profound.user.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByProviderAndProviderId(
            String provider,
            String providerId
    );
    Optional<User> findByUserId(Long userId);

    //    // 사용자 ID 존재 여부 확인
//    boolean existsByUserId(String userId);
//
//    // 사용자 ID와 비밀번호로 조회 (로그인용)
//    Optional<UserEntity> findByUserIdAndUserPassword(String userId, String userPassword);
//
    List<User> findByUserName(String name);
}
