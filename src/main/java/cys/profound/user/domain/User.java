package cys.profound.user.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "userId")
    private Long userId;

    @Column(name = "userEmail", nullable = false)
    private String userEmail;

    @Column(name = "userName", nullable = false)
    private String userName;

    @Column(name = "provider", nullable = false)
    private String provider;

    @Column(name = "providerId", nullable = false)
    private String providerId;
    // 계정 생성일
    @Column(name = "createdAt", nullable = false)
    private LocalDateTime createdAt;
    // 마지막 로그인
    @Column(name = "updateAt", nullable = false)
    private LocalDateTime updateAt;

    @Column(name = "refreshToken", length = 500, nullable = true)
    private String refreshToken;
//    @OneToMany(mappedBy = "userEntity", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<MembershipEntity> memberships = new ArrayList<>();
}
