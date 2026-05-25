package cys.profound.common.oauth;

import cys.profound.common.token.JwtTokenProvider;
import cys.profound.user.domain.User;
import cys.profound.user.repository.UserRepository;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CustomOAuth2SuccessHandler implements AuthenticationSuccessHandler {

    @Autowired
    private JwtTokenProvider jwtTokenProvider;
    @Autowired
    private UserRepository userRepository;

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication) throws IOException {

        CustomUserPrincipal user = (CustomUserPrincipal) authentication.getPrincipal();

        // ⚡ CustomUserPrincipal에서 값 가져오기
        Long userId = user.getUserId();       // 사용자 고유 DB ID
        System.out.println("유저 고유 아이디 : " + userId);

        String accessToken = jwtTokenProvider.createAccessToken(userId);
        String refreshToken = jwtTokenProvider.createRefreshToken(userId);

        System.out.println(accessToken);
        System.out.println(refreshToken);

        Cookie cookie = new Cookie("refreshToken", refreshToken);
        cookie.setHttpOnly(true);           // JS 접근 불가
        cookie.setSecure(true);             // HTTPS에서만 전송
        cookie.setPath("/");                // 모든 경로에서 쿠키 전송
        cookie.setMaxAge(7 * 24 * 60 * 60); // 7일

        // SameSite=None 설정
        response.setHeader("Set-Cookie",
                "refreshToken=" + refreshToken
                        + "; Path=/"
                        + "; HttpOnly"
                        + "; Secure"
                        + "; SameSite=None");

        // ⭐ DB에 refreshToken 저장
        User entity = userRepository.findByUserId(userId).orElseThrow();
        entity.setRefreshToken(refreshToken);
        userRepository.save(entity);

        String redirectUrl =
                "http://localhost:3000/oauth/callback"
                        + "?accessToken=" + accessToken;
        response.sendRedirect(redirectUrl);
    }
}
