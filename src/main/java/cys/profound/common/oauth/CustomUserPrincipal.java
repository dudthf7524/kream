package cys.profound.common.oauth;

import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.core.user.OAuth2User;

import java.util.Collection;
import java.util.List;
import java.util.Map;

@Getter
@Setter
public class CustomUserPrincipal implements OAuth2User {
    private Long userId;
    private String email;
    private String name;
    private String providerId; // 네이버 고유 ID
    private Map<String, Object> attributes; // 네이버 전체 response

    public CustomUserPrincipal(Long userId, String email, String name, String providerId
//                               Map<String, Object> attributes
    ) {
        this.userId = userId;
        this.email = email;
        this.name = name;
        this.providerId = providerId;
//        this.attributes = attributes;
    }

    @Override
    public Map<String, Object> getAttributes() {
        return attributes;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }

//    @Override
//    public String getName() {
//        return this.providerId; // 고유 식별자
//    }
}

