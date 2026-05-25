package cys.profound.common.oauth;

import cys.profound.user.domain.User;
import cys.profound.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService extends DefaultOAuth2UserService {
    private final UserService userService;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) {
        OAuth2User oauth2User = super.loadUser(userRequest);
        String provider = userRequest.getClientRegistration().getRegistrationId();

        String email = null;
        String name = null;
        String providerId = null;
        Long userId = null;
        if (provider.equals("naver")) {
            Map<String, Object> attributes = (Map<String, Object>) oauth2User.getAttributes().get("response");
            email = (String) attributes.get("email");
            name = (String) attributes.get("name");
            providerId = (String) attributes.get("id");
            User user = userService.oauthLogin(provider, providerId, email, name);
            userId = user.getUserId();
        } else if (provider.equals("kakao")) {
            Map<String, Object> attributes = oauth2User.getAttributes();
            providerId = attributes.get("id").toString();
            Map<String, Object> kakaoAccount = (Map<String, Object>) attributes.get("kakao_account");
            email = (String) kakaoAccount.get("email");  // email
            Map<String, Object> profile = (Map<String, Object>) kakaoAccount.get("profile");
            name = (String) profile.get("nickname");
            User user = userService.oauthLogin(provider, providerId, email, name);
            userId = user.getUserId();
        }
        return new CustomUserPrincipal(userId, email, name, providerId);
    }
}